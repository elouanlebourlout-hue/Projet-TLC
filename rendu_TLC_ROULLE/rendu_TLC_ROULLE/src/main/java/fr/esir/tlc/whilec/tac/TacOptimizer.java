package fr.esir.tlc.whilec.tac;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Optimiseur peephole sur le code 3 adresses :
 *  1. Elimination des instructions NOP.
 *  2. Elimination des copies triviales (x = x).
 *  3. Fusion de temporaires a usage unique (t = op ... ; dst = t -> dst = op ...).
 *  4. Elimination des sauts vers l'etiquette immediatement suivante.
 *  5. Elimination des etiquettes non referencees.
 */
public class TacOptimizer {

    public void optimize(TacProgram program) {
        for (TacFunction fn : program.getFunctions()) {
            optimizeFunction(fn);
        }
    }

    private void optimizeFunction(TacFunction fn) {
        List<TacInstruction> code = fn.getInstructions();
        boolean changed;
        do {
            changed = false;
            List<TacInstruction> next = new ArrayList<>(code.size());

            for (TacInstruction ins : code) {
                if (ins.getOp() == TacOp.NOP) {
                    changed = true;
                    continue;
                }
                if (ins.getOp() == TacOp.COPY && ins.getDst().equals(ins.getArg1())) {
                    changed = true;
                    continue;
                }
                next.add(ins);
            }

            List<TacInstruction> noRedundantGoto = new ArrayList<>(next.size());
            for (int i = 0; i < next.size(); i++) {
                TacInstruction cur = next.get(i);
                if (cur.getOp() == TacOp.GOTO && i + 1 < next.size()) {
                    TacInstruction after = next.get(i + 1);
                    if (after.getOp() == TacOp.LABEL && cur.getDst().equals(after.getDst())) {
                        changed = true;
                        continue;
                    }
                }
                noRedundantGoto.add(cur);
            }

            Set<String> usedLabels = new HashSet<>();
            for (TacInstruction ins : noRedundantGoto) {
                if (ins.getOp() == TacOp.GOTO || ins.getOp() == TacOp.IF_FALSE || ins.getOp() == TacOp.IF_ZERO) {
                    usedLabels.add(ins.getDst());
                }
            }
            List<TacInstruction> cleaned = new ArrayList<>(noRedundantGoto.size());
            for (TacInstruction ins : noRedundantGoto) {
                if (ins.getOp() == TacOp.LABEL && !usedLabels.contains(ins.getDst())) {
                    changed = true;
                    continue;
                }
                cleaned.add(ins);
            }

            List<TacInstruction> folded = new ArrayList<>(cleaned.size());
            for (int i = 0; i < cleaned.size(); i++) {
                TacInstruction cur = cleaned.get(i);
                if (i + 1 < cleaned.size() && cur.getDst() != null && cur.getDst().startsWith("t")) {
                    TacInstruction after = cleaned.get(i + 1);
                    if (after.getOp() == TacOp.COPY && cur.getDst().equals(after.getArg1())
                            && isSingleUseTemp(cleaned, i + 1, cur.getDst())
                            && isFoldableProducer(cur.getOp())) {
                        folded.add(new TacInstruction(cur.getOp(), after.getDst(), cur.getArg1(), cur.getArg2()));
                        i++;
                        changed = true;
                        continue;
                    }
                }
                folded.add(cur);
            }

            code.clear();
            code.addAll(folded);
        } while (changed);
    }

    private boolean isFoldableProducer(TacOp op) {
        return op == TacOp.NIL || op == TacOp.SYM || op == TacOp.COPY
                || op == TacOp.CONS || op == TacOp.HD || op == TacOp.TL || op == TacOp.EQ;
    }

    private boolean isSingleUseTemp(List<TacInstruction> code, int copyIndex, String temp) {
        for (int i = 0; i < code.size(); i++) {
            if (i == copyIndex || i == copyIndex - 1) continue;
            TacInstruction ins = code.get(i);
            if (temp.equals(ins.getDst()) || temp.equals(ins.getArg1()) || temp.equals(ins.getArg2())) {
                return false;
            }
            if (ins.getList1().contains(temp) || ins.getList2().contains(temp)) {
                return false;
            }
        }
        return true;
    }
}
