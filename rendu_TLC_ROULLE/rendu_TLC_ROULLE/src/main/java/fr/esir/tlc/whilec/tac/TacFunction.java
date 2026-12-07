package fr.esir.tlc.whilec.tac;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class TacFunction {
    private final String name;
    private final List<String> params;
    private final List<String> outputs;
    private final Set<String> treeTemps = new LinkedHashSet<>();
    private final Set<String> intTemps = new LinkedHashSet<>();
    private final List<TacInstruction> instructions = new ArrayList<>();

    public TacFunction(String name, List<String> params, List<String> outputs) {
        this.name = name;
        this.params = List.copyOf(params);
        this.outputs = List.copyOf(outputs);
    }

    public String getName() { return name; }
    public List<String> getParams() { return params; }
    public List<String> getOutputs() { return outputs; }
    public Set<String> getTreeTemps() { return treeTemps; }
    public Set<String> getIntTemps() { return intTemps; }
    public List<TacInstruction> getInstructions() { return instructions; }
    public void add(TacInstruction instr) { instructions.add(instr); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("func ").append(name)
          .append("(").append(String.join(", ", params)).append(") -> (")
          .append(String.join(", ", outputs)).append(") {\n");
        for (TacInstruction i : instructions) {
            sb.append(i).append('\n');
        }
        sb.append("}\n");
        return sb.toString();
    }
}
