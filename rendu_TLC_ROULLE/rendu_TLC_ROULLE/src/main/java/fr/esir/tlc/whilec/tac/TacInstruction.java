package fr.esir.tlc.whilec.tac;

import java.util.Collections;
import java.util.List;

public class TacInstruction {
    private final TacOp op;
    private final String dst;
    private final String arg1;
    private final String arg2;
    private final List<String> list1;
    private final List<String> list2;

    public TacInstruction(TacOp op, String dst, String arg1, String arg2) {
        this(op, dst, arg1, arg2, Collections.emptyList(), Collections.emptyList());
    }

    public TacInstruction(TacOp op, String dst, String arg1, String arg2,
                          List<String> list1, List<String> list2) {
        this.op = op;
        this.dst = dst;
        this.arg1 = arg1;
        this.arg2 = arg2;
        this.list1 = List.copyOf(list1);
        this.list2 = List.copyOf(list2);
    }

    public static TacInstruction nop() { return new TacInstruction(TacOp.NOP, null, null, null); }
    public static TacInstruction label(String lbl) { return new TacInstruction(TacOp.LABEL, lbl, null, null); }
    public static TacInstruction nil(String dst) { return new TacInstruction(TacOp.NIL, dst, null, null); }
    public static TacInstruction sym(String dst, String sym) { return new TacInstruction(TacOp.SYM, dst, sym, null); }
    public static TacInstruction copy(String dst, String src) { return new TacInstruction(TacOp.COPY, dst, src, null); }
    public static TacInstruction cons(String dst, String l, String r) { return new TacInstruction(TacOp.CONS, dst, l, r); }
    public static TacInstruction hd(String dst, String src) { return new TacInstruction(TacOp.HD, dst, src, null); }
    public static TacInstruction tl(String dst, String src) { return new TacInstruction(TacOp.TL, dst, src, null); }
    public static TacInstruction eq(String dst, String l, String r) { return new TacInstruction(TacOp.EQ, dst, l, r); }
    public static TacInstruction toInt(String cnt, String src) { return new TacInstruction(TacOp.TO_INT, cnt, src, null); }
    public static TacInstruction ifZero(String cnt, String lbl) { return new TacInstruction(TacOp.IF_ZERO, lbl, cnt, null); }
    public static TacInstruction dec(String cnt) { return new TacInstruction(TacOp.DEC, cnt, null, null); }
    public static TacInstruction ifFalse(String cond, String lbl) { return new TacInstruction(TacOp.IF_FALSE, lbl, cond, null); }
    public static TacInstruction goTo(String lbl) { return new TacInstruction(TacOp.GOTO, lbl, null, null); }
    public static TacInstruction call(String func, List<String> args, List<String> rets) {
        return new TacInstruction(TacOp.CALL, func, null, null, args, rets);
    }
    public static TacInstruction ret(List<String> values) {
        return new TacInstruction(TacOp.RET, null, null, null, values, Collections.emptyList());
    }

    public TacOp getOp() { return op; }
    public String getDst() { return dst; }
    public String getArg1() { return arg1; }
    public String getArg2() { return arg2; }
    public List<String> getList1() { return list1; }
    public List<String> getList2() { return list2; }

    @Override
    public String toString() {
        switch (op) {
            case NOP:      return "    nop";
            case LABEL:    return dst + ":";
            case NIL:      return "    " + dst + " = nil";
            case SYM:      return "    " + dst + " = sym \"" + arg1 + "\"";
            case COPY:     return "    " + dst + " = " + arg1;
            case CONS:     return "    " + dst + " = cons " + arg1 + ", " + arg2;
            case HD:       return "    " + dst + " = hd " + arg1;
            case TL:       return "    " + dst + " = tl " + arg1;
            case EQ:       return "    " + dst + " = eq " + arg1 + ", " + arg2;
            case TO_INT:   return "    " + dst + " = to_int " + arg1;
            case IF_ZERO:  return "    if_zero " + arg1 + " goto " + dst;
            case DEC:      return "    dec " + dst;
            case IF_FALSE: return "    if_false " + arg1 + " goto " + dst;
            case GOTO:     return "    goto " + dst;
            case CALL:     return "    " + String.join(", ", list2) + " = call " + dst
                                  + "(" + String.join(", ", list1) + ")";
            case RET:      return "    ret " + String.join(", ", list1);
            default:       throw new IllegalStateException("Op inconnue: " + op);
        }
    }
}
