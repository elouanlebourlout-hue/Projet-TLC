package fr.esir.tlc.whilec.backend;

import fr.esir.tlc.whilec.tac.TacFunction;
import fr.esir.tlc.whilec.tac.TacInstruction;
import fr.esir.tlc.whilec.tac.TacProgram;

import java.util.ArrayList;
import java.util.List;

/**
 * Backend traduisant le code 3 adresses (TAC) en code C99 autonome.
 */
public class CBackend {

    public String emit(TacProgram program) {
        StringBuilder sb = new StringBuilder();
        sb.append("/* Code C99 genere automatiquement par le compilateur While (whilec) */\n");
        sb.append("#include <stdio.h>\n");
        sb.append("#include <stdlib.h>\n");
        sb.append("#include \"while_runtime.h\"\n\n");

        sb.append("/* Prototypes des fonctions While */\n");
        for (TacFunction fn : program.getFunctions()) {
            sb.append(formatSignature(fn)).append(";\n");
        }
        sb.append("\n");

        for (TacFunction fn : program.getFunctions()) {
            emitFunction(fn, sb);
            sb.append("\n");
        }

        TacFunction mainFn = program.getFunctions().stream()
                .filter(f -> f.getName().equals("main"))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Fonction main introuvable."));
        emitMain(mainFn, sb);

        return sb.toString();
    }

    private String mangleId(String raw) {
        StringBuilder sb = new StringBuilder(raw.length() + 4);
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (c == '_') sb.append("__");
            else if (c == '!') sb.append("_b");
            else if (c == '?') sb.append("_q");
            else sb.append(c);
        }
        return sb.toString();
    }

    private String cFunc(String whileName) { return "wf_" + mangleId(whileName); }
    private String cVar(String tacVar) { return "r_" + mangleId(tacVar); }

    private String escapeCString(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String formatSignature(TacFunction fn) {
        List<String> parts = new ArrayList<>();
        for (String p : fn.getParams()) {
            parts.add("WNode *" + cVar(p));
        }
        for (int i = 0; i < fn.getOutputs().size(); i++) {
            parts.add("WNode **out_" + i);
        }
        return "static void " + cFunc(fn.getName()) + "(" + String.join(", ", parts) + ")";
    }

    private void emitFunction(TacFunction fn, StringBuilder sb) {
        sb.append(formatSignature(fn)).append(" {\n");

        for (String t : fn.getTreeTemps()) {
            sb.append("    WNode *").append(cVar(t)).append(" = w_nil();\n");
            sb.append("    (void)").append(cVar(t)).append(";\n");
        }
        for (String c : fn.getIntTemps()) {
            sb.append("    long ").append(cVar(c)).append(" = 0;\n");
        }
        if (!fn.getTreeTemps().isEmpty() || !fn.getIntTemps().isEmpty()) {
            sb.append("\n");
        }

        for (TacInstruction ins : fn.getInstructions()) {
            switch (ins.getOp()) {
                case NOP:
                    sb.append("    /* nop */\n");
                    break;
                case LABEL:
                    sb.append(ins.getDst()).append(":;\n");
                    break;
                case NIL:
                    sb.append("    ").append(cVar(ins.getDst())).append(" = w_nil();\n");
                    break;
                case SYM:
                    sb.append("    ").append(cVar(ins.getDst()))
                      .append(" = w_sym(\"").append(escapeCString(ins.getArg1())).append("\");\n");
                    break;
                case COPY:
                    sb.append("    ").append(cVar(ins.getDst()))
                      .append(" = ").append(cVar(ins.getArg1())).append(";\n");
                    break;
                case CONS:
                    sb.append("    ").append(cVar(ins.getDst()))
                      .append(" = w_cons(").append(cVar(ins.getArg1()))
                      .append(", ").append(cVar(ins.getArg2())).append(");\n");
                    break;
                case HD:
                    sb.append("    ").append(cVar(ins.getDst()))
                      .append(" = w_hd(").append(cVar(ins.getArg1())).append(");\n");
                    break;
                case TL:
                    sb.append("    ").append(cVar(ins.getDst()))
                      .append(" = w_tl(").append(cVar(ins.getArg1())).append(");\n");
                    break;
                case EQ:
                    sb.append("    ").append(cVar(ins.getDst()))
                      .append(" = w_eq(").append(cVar(ins.getArg1()))
                      .append(", ").append(cVar(ins.getArg2())).append(");\n");
                    break;
                case TO_INT:
                    sb.append("    ").append(cVar(ins.getDst()))
                      .append(" = w_to_int(").append(cVar(ins.getArg1())).append(");\n");
                    break;
                case IF_ZERO:
                    sb.append("    if (").append(cVar(ins.getArg1()))
                      .append(" <= 0) goto ").append(ins.getDst()).append(";\n");
                    break;
                case DEC:
                    sb.append("    ").append(cVar(ins.getDst())).append("--;\n");
                    break;
                case IF_FALSE:
                    sb.append("    if (!w_to_bool(").append(cVar(ins.getArg1()))
                      .append(")) goto ").append(ins.getDst()).append(";\n");
                    break;
                case GOTO:
                    sb.append("    goto ").append(ins.getDst()).append(";\n");
                    break;
                case CALL: {
                    List<String> callArgs = new ArrayList<>();
                    for (String a : ins.getList1()) callArgs.add(cVar(a));
                    for (String r : ins.getList2()) callArgs.add("&" + cVar(r));
                    sb.append("    ").append(cFunc(ins.getDst()))
                      .append("(").append(String.join(", ", callArgs)).append(");\n");
                    break;
                }
                case RET: {
                    List<String> vals = ins.getList1();
                    for (int i = 0; i < vals.size(); i++) {
                        sb.append("    *out_").append(i).append(" = ")
                          .append(cVar(vals.get(i))).append(";\n");
                    }
                    sb.append("    return;\n");
                    break;
                }
            }
        }
        sb.append("}\n");
    }

    private void emitMain(TacFunction mainFn, StringBuilder sb) {
        int inCount = mainFn.getParams().size();
        int outCount = mainFn.getOutputs().size();

        sb.append("int main(int argc, char **argv) {\n");
        sb.append("    if (argc - 1 != ").append(inCount).append(") {\n");
        sb.append("        fprintf(stderr, \"Erreur : 'main' attend ").append(inCount)
          .append(" argument(s), mais %d fourni(s).\\n\", argc - 1);\n");
        sb.append("        fprintf(stderr, \"Usage  : %s");
        for (int i = 0; i < inCount; i++) {
            sb.append(" <arg").append(i + 1).append(">");
        }
        sb.append("\\n\", argv[0]);\n");
        sb.append("        return 1;\n");
        sb.append("    }\n\n");
        sb.append("    w_runtime_init();\n\n");

        for (int i = 0; i < inCount; i++) {
            sb.append("    WNode *in_").append(i).append(" = w_parse_arg(argv[").append(i + 1).append("]);\n");
        }
        for (int i = 0; i < outCount; i++) {
            sb.append("    WNode *out_").append(i).append(" = w_nil();\n");
        }

        List<String> callArgs = new ArrayList<>();
        for (int i = 0; i < inCount; i++) callArgs.add("in_" + i);
        for (int i = 0; i < outCount; i++) callArgs.add("&out_" + i);

        sb.append("\n    ").append(cFunc("main")).append("(").append(String.join(", ", callArgs)).append(");\n\n");

        for (int i = 0; i < outCount; i++) {
            sb.append("    w_pretty_print(out_").append(i).append(", stdout);\n");
            sb.append("    putchar('\\n');\n");
        }

        sb.append("\n    w_runtime_destroy();\n");
        sb.append("    return 0;\n");
        sb.append("}\n");
    }
}
