package fr.esir.tlc.whilec.semantic;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * Table des symboles globale du programme While.
 */
public class SymbolTable {
    private final Map<String, FunctionSignature> functions = new LinkedHashMap<>();
    private final Set<String> literalSymbols = new LinkedHashSet<>();

    public boolean containsFunction(String name) { return functions.containsKey(name); }
    public void addFunction(FunctionSignature sig) { functions.put(sig.getName(), sig); }
    public FunctionSignature getFunction(String name) { return functions.get(name); }
    public Collection<FunctionSignature> getFunctions() { return Collections.unmodifiableCollection(functions.values()); }
    public void registerSymbol(String sym) { literalSymbols.add(sym); }
    public Set<String> getLiteralSymbols() { return Collections.unmodifiableSet(literalSymbols); }
}
