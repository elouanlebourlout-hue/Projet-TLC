package fr.esir.tlc.whilec.semantic;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Descripteur d'une fonction While dans la table des symboles.
 */
public class FunctionSignature {
    private final String name;
    private final List<String> params;
    private final List<String> outputs;
    private final int line;
    private final Set<String> localVariables = new LinkedHashSet<>();

    public FunctionSignature(String name, List<String> params, List<String> outputs, int line) {
        this.name = name;
        this.params = List.copyOf(params);
        this.outputs = List.copyOf(outputs);
        this.line = line;
        this.localVariables.addAll(params);
        this.localVariables.addAll(outputs);
    }

    public String getName() { return name; }
    public List<String> getParams() { return params; }
    public List<String> getOutputs() { return outputs; }
    public int getInputArity() { return params.size(); }
    public int getOutputArity() { return outputs.size(); }
    public int getLine() { return line; }

    public void registerLocal(String varName) {
        localVariables.add(varName);
    }

    public Set<String> getLocalVariables() {
        return Collections.unmodifiableSet(localVariables);
    }

    @Override
    public String toString() {
        return String.format("%s : (%d) -> (%d) [ligne %d, locales=%s]",
                name, getInputArity(), getOutputArity(), line, localVariables);
    }
}
