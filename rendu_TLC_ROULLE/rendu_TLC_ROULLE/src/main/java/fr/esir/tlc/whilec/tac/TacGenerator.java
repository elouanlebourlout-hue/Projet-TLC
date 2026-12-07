package fr.esir.tlc.whilec.tac;

import fr.esir.tlc.whilec.ast.AstVisitor;
import fr.esir.tlc.whilec.semantic.FunctionSignature;
import fr.esir.tlc.whilec.semantic.SymbolTable;
import org.antlr.runtime.tree.Tree;

import java.util.ArrayList;
import java.util.List;

public class TacGenerator {

    private final SymbolTable symbolTable;
    private TacFunction currentFn;
    private int tempCounter = 0;
    private int intCounter = 0;
    private int labelCounter = 0;

    public TacGenerator(SymbolTable symbolTable) {
        this.symbolTable = symbolTable;
    }

    public TacProgram generate(Tree programNode) {
        TacProgram program = new TacProgram();
        for (int i = 0; i < programNode.getChildCount(); i++) {
            program.addFunction(generateFunction(programNode.getChild(i)));
        }
        return program;
    }

    private String varName(String userVar) { return "v_" + userVar; }

    private String newTemp() {
        String t = "t" + (tempCounter++);
        currentFn.getTreeTemps().add(t);
        return t;
    }

    private String newIntTemp() {
        String c = "c" + (intCounter++);
        currentFn.getIntTemps().add(c);
        return c;
    }

    private String newLabel(String hint) {
        return "L" + (labelCounter++) + "_" + hint;
    }

    private TacFunction generateFunction(Tree funcNode) {
        String name = funcNode.getChild(0).getText();
        FunctionSignature sig = symbolTable.getFunction(name);

        tempCounter = 0;
        intCounter = 0;
        labelCounter = 0;

        List<String> params = sig.getParams().stream().map(this::varName).toList();
        List<String> outputs = sig.getOutputs().stream().map(this::varName).toList();
        currentFn = new TacFunction(name, params, outputs);

        for (String local : sig.getLocalVariables()) {
            String vn = varName(local);
            if (!params.contains(vn)) {
                currentFn.getTreeTemps().add(vn);
                currentFn.add(TacInstruction.nil(vn));
            }
        }

        new GeneratorVisitor().visit(funcNode.getChild(2));
        currentFn.add(TacInstruction.ret(outputs));
        return currentFn;
    }

    private class GeneratorVisitor extends AstVisitor<List<String>> {

        @Override
        protected List<String> visitCommands(Tree node) {
            for (int i = 0; i < node.getChildCount(); i++) {
                visit(node.getChild(i));
            }
            return List.of();
        }

        @Override
        protected List<String> visitNop(Tree node) {
            currentFn.add(TacInstruction.nop());
            return List.of();
        }

        @Override
        protected List<String> visitAssign(Tree node) {
            Tree varsNode = node.getChild(0);
            Tree exprsNode = node.getChild(1);

            List<String> rhsTemps = new ArrayList<>();
            for (int i = 0; i < exprsNode.getChildCount(); i++) {
                List<String> vals = visit(exprsNode.getChild(i));
                for (String v : vals) {
                    String snapshot = newTemp();
                    currentFn.add(TacInstruction.copy(snapshot, v));
                    rhsTemps.add(snapshot);
                }
            }

            for (int i = 0; i < varsNode.getChildCount(); i++) {
                String dst = varName(varsNode.getChild(i).getText());
                currentFn.add(TacInstruction.copy(dst, rhsTemps.get(i)));
            }
            return List.of();
        }

        @Override
        protected List<String> visitIf(Tree node) {
            String cond = visit(node.getChild(0)).get(0);
            boolean hasElse = node.getChildCount() == 3;
            if (hasElse) {
                String lblElse = newLabel("else");
                String lblEnd = newLabel("endif");
                currentFn.add(TacInstruction.ifFalse(cond, lblElse));
                visit(node.getChild(1));
                currentFn.add(TacInstruction.goTo(lblEnd));
                currentFn.add(TacInstruction.label(lblElse));
                visit(node.getChild(2));
                currentFn.add(TacInstruction.label(lblEnd));
            } else {
                String lblEnd = newLabel("endif");
                currentFn.add(TacInstruction.ifFalse(cond, lblEnd));
                visit(node.getChild(1));
                currentFn.add(TacInstruction.label(lblEnd));
            }
            return List.of();
        }

        @Override
        protected List<String> visitWhile(Tree node) {
            String lblStart = newLabel("while");
            String lblEnd = newLabel("endwhile");
            currentFn.add(TacInstruction.label(lblStart));
            String cond = visit(node.getChild(0)).get(0);
            currentFn.add(TacInstruction.ifFalse(cond, lblEnd));
            visit(node.getChild(1));
            currentFn.add(TacInstruction.goTo(lblStart));
            currentFn.add(TacInstruction.label(lblEnd));
            return List.of();
        }

        @Override
        protected List<String> visitFor(Tree node) {
            String exprVal = visit(node.getChild(0)).get(0);
            String counter = newIntTemp();
            currentFn.add(TacInstruction.toInt(counter, exprVal));

            String lblStart = newLabel("for");
            String lblEnd = newLabel("endfor");
            currentFn.add(TacInstruction.label(lblStart));
            currentFn.add(TacInstruction.ifZero(counter, lblEnd));
            visit(node.getChild(1));
            currentFn.add(TacInstruction.dec(counter));
            currentFn.add(TacInstruction.goTo(lblStart));
            currentFn.add(TacInstruction.label(lblEnd));
            return List.of();
        }

        @Override
        protected List<String> visitForeach(Tree node) {
            String iterVar = varName(node.getChild(0).getText());
            String exprVal = visit(node.getChild(1)).get(0);

            String cursor = newTemp();
            currentFn.add(TacInstruction.copy(cursor, exprVal));

            String lblStart = newLabel("foreach");
            String lblEnd = newLabel("endforeach");
            currentFn.add(TacInstruction.label(lblStart));
            currentFn.add(TacInstruction.ifFalse(cursor, lblEnd));
            currentFn.add(TacInstruction.hd(iterVar, cursor));
            visit(node.getChild(2));
            currentFn.add(TacInstruction.tl(cursor, cursor));
            currentFn.add(TacInstruction.goTo(lblStart));
            currentFn.add(TacInstruction.label(lblEnd));
            return List.of();
        }

        @Override
        protected List<String> visitNil(Tree node) {
            String t = newTemp();
            currentFn.add(TacInstruction.nil(t));
            return List.of(t);
        }

        @Override
        protected List<String> visitVariable(Tree node) {
            return List.of(varName(node.getText()));
        }

        @Override
        protected List<String> visitSymbol(Tree node) {
            String t = newTemp();
            currentFn.add(TacInstruction.sym(t, node.getText()));
            return List.of(t);
        }

        @Override
        protected List<String> visitCons(Tree node) {
            int n = node.getChildCount();
            if (n == 0) return visitNil(node);
            if (n == 1) return visit(node.getChild(0));
            List<String> elems = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                elems.add(visit(node.getChild(i)).get(0));
            }
            String acc = elems.get(n - 1);
            for (int i = n - 2; i >= 0; i--) {
                String t = newTemp();
                currentFn.add(TacInstruction.cons(t, elems.get(i), acc));
                acc = t;
            }
            return List.of(acc);
        }

        @Override
        protected List<String> visitList(Tree node) {
            int n = node.getChildCount();
            String acc = newTemp();
            currentFn.add(TacInstruction.nil(acc));
            if (n == 0) return List.of(acc);
            List<String> elems = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                elems.add(visit(node.getChild(i)).get(0));
            }
            for (int i = n - 1; i >= 0; i--) {
                String t = newTemp();
                currentFn.add(TacInstruction.cons(t, elems.get(i), acc));
                acc = t;
            }
            return List.of(acc);
        }

        @Override
        protected List<String> visitHd(Tree node) {
            String arg = visit(node.getChild(0)).get(0);
            String t = newTemp();
            currentFn.add(TacInstruction.hd(t, arg));
            return List.of(t);
        }

        @Override
        protected List<String> visitTl(Tree node) {
            String arg = visit(node.getChild(0)).get(0);
            String t = newTemp();
            currentFn.add(TacInstruction.tl(t, arg));
            return List.of(t);
        }

        @Override
        protected List<String> visitEq(Tree node) {
            String left = visit(node.getChild(0)).get(0);
            String right = visit(node.getChild(1)).get(0);
            String t = newTemp();
            currentFn.add(TacInstruction.eq(t, left, right));
            return List.of(t);
        }

        @Override
        protected List<String> visitCall(Tree node) {
            String target = node.getChild(0).getText();
            FunctionSignature sig = symbolTable.getFunction(target);
            List<String> args = new ArrayList<>();
            for (int i = 1; i < node.getChildCount(); i++) {
                args.add(visit(node.getChild(i)).get(0));
            }
            List<String> rets = new ArrayList<>();
            for (int i = 0; i < sig.getOutputArity(); i++) {
                rets.add(newTemp());
            }
            currentFn.add(TacInstruction.call(target, args, rets));
            return rets;
        }
    }
}
