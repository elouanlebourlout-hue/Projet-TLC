package fr.esir.tlc.whilec.ast;

import fr.esir.tlc.whilec.parser.WhileParser;
import org.antlr.runtime.tree.Tree;

/**
 * Patron Visiteur generique sur l'interface Tree d'ANTLR 3.5.3.
 */
public abstract class AstVisitor<R> {

    public R visit(Tree node) {
        if (node == null) {
            return null;
        }
        switch (node.getType()) {
            case WhileParser.PROGRAM:  return visitProgram(node);
            case WhileParser.FUNC:     return visitFunction(node);
            case WhileParser.INPUT:    return visitInput(node);
            case WhileParser.OUTPUT:   return visitOutput(node);
            case WhileParser.COMMANDS: return visitCommands(node);
            case WhileParser.NOP:      return visitNop(node);
            case WhileParser.ASSIGN:   return visitAssign(node);
            case WhileParser.IF:       return visitIf(node);
            case WhileParser.WHILE:    return visitWhile(node);
            case WhileParser.FOR:      return visitFor(node);
            case WhileParser.FOREACH:  return visitForeach(node);
            case WhileParser.EQ:       return visitEq(node);
            case WhileParser.CONS:     return visitCons(node);
            case WhileParser.LIST:     return visitList(node);
            case WhileParser.HD:       return visitHd(node);
            case WhileParser.TL:       return visitTl(node);
            case WhileParser.CALL:     return visitCall(node);
            case WhileParser.NIL:      return visitNil(node);
            case WhileParser.VARIABLE: return visitVariable(node);
            case WhileParser.SYMBOL:   return visitSymbol(node);
            default:
                throw new IllegalStateException("Noeud AST inattendu : " + node.getText() + " (type=" + node.getType() + ")");
        }
    }

    protected R visitChildren(Tree node) {
        R result = null;
        for (int i = 0; i < node.getChildCount(); i++) {
            result = visit(node.getChild(i));
        }
        return result;
    }

    protected R visitProgram(Tree node)  { return visitChildren(node); }
    protected R visitFunction(Tree node) { return visitChildren(node); }
    protected R visitInput(Tree node)    { return visitChildren(node); }
    protected R visitOutput(Tree node)   { return visitChildren(node); }
    protected R visitCommands(Tree node) { return visitChildren(node); }
    protected R visitNop(Tree node)      { return null; }
    protected R visitAssign(Tree node)   { return visitChildren(node); }
    protected R visitIf(Tree node)       { return visitChildren(node); }
    protected R visitWhile(Tree node)    { return visitChildren(node); }
    protected R visitFor(Tree node)      { return visitChildren(node); }
    protected R visitForeach(Tree node)  { return visitChildren(node); }
    protected R visitEq(Tree node)       { return visitChildren(node); }
    protected R visitCons(Tree node)     { return visitChildren(node); }
    protected R visitList(Tree node)     { return visitChildren(node); }
    protected R visitHd(Tree node)       { return visitChildren(node); }
    protected R visitTl(Tree node)       { return visitChildren(node); }
    protected R visitCall(Tree node)     { return visitChildren(node); }
    protected R visitNil(Tree node)      { return null; }
    protected R visitVariable(Tree node) { return null; }
    protected R visitSymbol(Tree node)   { return null; }
}
