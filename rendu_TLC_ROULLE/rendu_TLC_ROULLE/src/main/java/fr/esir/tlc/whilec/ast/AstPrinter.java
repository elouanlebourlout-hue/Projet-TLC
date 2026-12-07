package fr.esir.tlc.whilec.ast;

import org.antlr.runtime.tree.Tree;

/**
 * Affichage indente et lisible de l'AST ANTLR 3.
 */
public final class AstPrinter {

    private AstPrinter() {}

    public static String format(Tree root) {
        StringBuilder sb = new StringBuilder();
        formatNode(root, "", true, sb);
        return sb.toString();
    }

    private static void formatNode(Tree node, String prefix, boolean isLast, StringBuilder sb) {
        if (node == null) {
            return;
        }
        sb.append(prefix);
        sb.append(isLast ? "+-- " : "|-- ");
        sb.append(node.getText());
        if (node.getLine() > 0) {
            sb.append(" [L").append(node.getLine()).append(":").append(node.getCharPositionInLine()).append("]");
        }
        sb.append('\n');

        int count = node.getChildCount();
        String childPrefix = prefix + (isLast ? "    " : "|   ");
        for (int i = 0; i < count; i++) {
            formatNode(node.getChild(i), childPrefix, i == count - 1, sb);
        }
    }
}
