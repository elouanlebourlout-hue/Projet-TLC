package fr.esir.tlc.whilec.tac;

import java.util.ArrayList;
import java.util.List;

public class TacProgram {
    private final List<TacFunction> functions = new ArrayList<>();

    public void addFunction(TacFunction fn) { functions.add(fn); }
    public List<TacFunction> getFunctions() { return functions; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (TacFunction fn : functions) {
            sb.append(fn).append('\n');
        }
        return sb.toString();
    }
}
