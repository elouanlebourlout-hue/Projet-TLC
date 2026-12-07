package fr.esir.tlc.whilec.semantic;

import fr.esir.tlc.whilec.ast.AstVisitor;
import org.antlr.runtime.tree.Tree;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Analyseur semantique en deux passes :
 *  Passe 1 : Collecte des signatures, detection de definitions multiples et parametres dupliques.
 *  Passe 2 : Verification des appels (existence, arites entree/sortie), affectations multiples,
 *            et recensement des variables locales.
 */
public class SemanticAnalyzer {

    private final SymbolTable symbolTable = new SymbolTable();
    private final List<String> errors = new ArrayList<>();

    public SymbolTable analyze(Tree programNode) throws SemanticException {
        collectSignatures(programNode);

        if (!symbolTable.containsFunction("main")) {
            errors.add("Erreur semantique : aucune fonction 'main' definie dans le programme.");
        }

        new BodyValidator().visit(programNode);

        if (!errors.isEmpty()) {
            throw new SemanticException(errors);
        }
        return symbolTable;
    }

    private void addError(Tree node, String msg) {
        if (node != null && node.getLine() > 0) {
            errors.add(String.format("Erreur semantique [ligne %d, col %d] : %s",
                    node.getLine(), node.getCharPositionInLine(), msg));
        } else {
            errors.add("Erreur semantique : " + msg);
        }
    }

    private void collectSignatures(Tree programNode) {
        for (int i = 0; i < programNode.getChildCount(); i++) {
            Tree funcNode = programNode.getChild(i);
            Tree nameNode = funcNode.getChild(0);
            Tree inputNode = funcNode.getChild(1);
            Tree outputNode = funcNode.getChild(3);

            String funcName = nameNode.getText();
            if (symbolTable.containsFunction(funcName)) {
                FunctionSignature prev = symbolTable.getFunction(funcName);
                addError(nameNode, "definition multiple de la fonction '" + funcName
                        + "' (deja definie a la ligne " + prev.getLine() + ").");
                continue;
            }

            List<String> params = new ArrayList<>();
            Set<String> seenParams = new HashSet<>();
            for (int p = 0; p < inputNode.getChildCount(); p++) {
                Tree pNode = inputNode.getChild(p);
                String pName = pNode.getText();
                if (!seenParams.add(pName)) {
                    addError(pNode, "parametre d'entree duplique '" + pName
                            + "' dans la fonction '" + funcName + "'.");
                }
                params.add(pName);
            }

            List<String> outputs = new ArrayList<>();
            for (int o = 0; o < outputNode.getChildCount(); o++) {
                outputs.add(outputNode.getChild(o).getText());
            }
            if (outputs.isEmpty()) {
                addError(outputNode, "la fonction '" + funcName
                        + "' doit retourner au moins une valeur.");
            }

            symbolTable.addFunction(new FunctionSignature(funcName, params, outputs, nameNode.getLine()));
        }
    }

    private class BodyValidator extends AstVisitor<Integer> {
        private FunctionSignature currentFunc;

        @Override
        protected Integer visitFunction(Tree node) {
            String funcName = node.getChild(0).getText();
            currentFunc = symbolTable.getFunction(funcName);
            if (currentFunc != null) {
                visit(node.getChild(2));
            }
            currentFunc = null;
            return 0;
        }

        @Override
        protected Integer visitAssign(Tree node) {
            Tree varsNode = node.getChild(0);
            Tree exprsNode = node.getChild(1);

            int lhsCount = varsNode.getChildCount();
            for (int i = 0; i < lhsCount; i++) {
                currentFunc.registerLocal(varsNode.getChild(i).getText());
            }

            int rhsTotal = 0;
            boolean rhsValid = true;
            for (int i = 0; i < exprsNode.getChildCount(); i++) {
                int arity = visit(exprsNode.getChild(i));
                if (arity < 0) {
                    rhsValid = false;
                } else {
                    rhsTotal += arity;
                }
            }

            if (rhsValid && lhsCount != rhsTotal) {
                addError(node, "affectation invalide dans '" + currentFunc.getName()
                        + "' : " + lhsCount + " variable(s) a gauche mais "
                        + rhsTotal + " valeur(s) produite(s) a droite.");
            }
            return 0;
        }

        private void expectSingleValue(Tree exprNode, String context) {
            int arity = visit(exprNode);
            if (arity >= 0 && arity != 1) {
                addError(exprNode, context + " attend exactement 1 valeur, mais l'expression en produit " + arity + ".");
            }
        }

        @Override
        protected Integer visitIf(Tree node) {
            expectSingleValue(node.getChild(0), "la condition de 'if'");
            visit(node.getChild(1));
            if (node.getChildCount() == 3) {
                visit(node.getChild(2));
            }
            return 0;
        }

        @Override
        protected Integer visitWhile(Tree node) {
            expectSingleValue(node.getChild(0), "la condition de 'while'");
            visit(node.getChild(1));
            return 0;
        }

        @Override
        protected Integer visitFor(Tree node) {
            expectSingleValue(node.getChild(0), "l'expression de 'for'");
            visit(node.getChild(1));
            return 0;
        }

        @Override
        protected Integer visitForeach(Tree node) {
            currentFunc.registerLocal(node.getChild(0).getText());
            expectSingleValue(node.getChild(1), "l'expression de 'foreach'");
            visit(node.getChild(2));
            return 0;
        }

        @Override
        protected Integer visitEq(Tree node) {
            expectSingleValue(node.getChild(0), "l'operande gauche de '=?'");
            expectSingleValue(node.getChild(1), "l'operande droit de '=?'");
            return 1;
        }

        @Override
        protected Integer visitCons(Tree node) {
            for (int i = 0; i < node.getChildCount(); i++) {
                expectSingleValue(node.getChild(i), "un argument de 'cons'");
            }
            return 1;
        }

        @Override
        protected Integer visitList(Tree node) {
            for (int i = 0; i < node.getChildCount(); i++) {
                expectSingleValue(node.getChild(i), "un argument de 'list'");
            }
            return 1;
        }

        @Override
        protected Integer visitHd(Tree node) {
            expectSingleValue(node.getChild(0), "l'argument de 'hd'");
            return 1;
        }

        @Override
        protected Integer visitTl(Tree node) {
            expectSingleValue(node.getChild(0), "l'argument de 'tl'");
            return 1;
        }

        @Override
        protected Integer visitCall(Tree node) {
            Tree nameNode = node.getChild(0);
            String target = nameNode.getText();
            int argCount = node.getChildCount() - 1;

            for (int i = 1; i < node.getChildCount(); i++) {
                expectSingleValue(node.getChild(i), "l'argument " + i + " de l'appel '" + target + "'");
            }

            if (!symbolTable.containsFunction(target)) {
                addError(nameNode, "appel a une fonction non definie '" + target + "'.");
                return -1;
            }

            FunctionSignature sig = symbolTable.getFunction(target);
            if (argCount != sig.getInputArity()) {
                addError(nameNode, "nombre d'arguments incorrect pour '" + target
                        + "' : attendu " + sig.getInputArity() + ", recu " + argCount + ".");
            }
            return sig.getOutputArity();
        }

        @Override
        protected Integer visitNil(Tree node) { return 1; }

        @Override
        protected Integer visitVariable(Tree node) {
            currentFunc.registerLocal(node.getText());
            return 1;
        }

        @Override
        protected Integer visitSymbol(Tree node) {
            symbolTable.registerSymbol(node.getText());
            return 1;
        }
    }
}
