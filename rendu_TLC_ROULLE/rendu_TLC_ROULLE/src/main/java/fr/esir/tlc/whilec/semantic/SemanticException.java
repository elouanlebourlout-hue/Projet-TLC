package fr.esir.tlc.whilec.semantic;

import java.util.List;

public class SemanticException extends Exception {
    private final List<String> errors;

    public SemanticException(List<String> errors) {
        super(String.join("\n", errors));
        this.errors = List.copyOf(errors);
    }

    public List<String> getErrors() { return errors; }
}
