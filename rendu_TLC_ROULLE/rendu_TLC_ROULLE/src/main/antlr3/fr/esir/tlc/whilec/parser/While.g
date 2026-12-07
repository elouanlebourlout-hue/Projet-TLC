grammar While;

options {
    language = Java;
    output = AST;
    ASTLabelType = CommonTree;
    backtrack = false;
    k = 2;
}

tokens {
    PROGRAM;
    FUNC;
    INPUT;
    OUTPUT;
    COMMANDS;
    NOP;
    ASSIGN;
    VARS;
    EXPRS;
    IF;
    WHILE;
    FOR;
    FOREACH;
    EQ;
    CONS;
    LIST;
    HD;
    TL;
    CALL;
    NIL;
}

@header {
    package fr.esir.tlc.whilec.parser;
}

@lexer::header {
    package fr.esir.tlc.whilec.parser;
}

@members {
    private boolean hasSyntaxError = false;

    @Override
    public void reportError(RecognitionException e) {
        hasSyntaxError = true;
        super.reportError(e);
    }

    public boolean hasSyntaxError() {
        return hasSyntaxError;
    }
}

@lexer::members {
    private boolean hasLexerError = false;

    @Override
    public void reportError(RecognitionException e) {
        hasLexerError = true;
        super.reportError(e);
    }

    public boolean hasLexerError() {
        return hasLexerError;
    }
}

// ============================================================================
// Regles syntaxiques
// ============================================================================

program
    : function+ EOF -> ^(PROGRAM function+)
    ;

function
    : 'function' SYMBOL ':' definition -> ^(FUNC SYMBOL definition)
    ;

definition
    : 'read' input '%' commands '%' 'write' output -> input commands output
    ;

input
    : inputSub? -> ^(INPUT inputSub?)
    ;

inputSub
    : VARIABLE (','! VARIABLE)*
    ;

output
    : VARIABLE (',' VARIABLE)* -> ^(OUTPUT VARIABLE+)
    ;

commands
    : command (';' command)* -> ^(COMMANDS command+)
    ;

command
    : 'nop' -> ^(NOP)
    | vars ':=' exprs -> ^(ASSIGN vars exprs)
    | 'if' expression 'then' c1=commands ('else' c2=commands)? 'fi'
        -> ^(IF expression $c1 $c2?)
    | 'while' expression 'do' commands 'od'
        -> ^(WHILE expression commands)
    | 'for' expression 'do' commands 'od'
        -> ^(FOR expression commands)
    | 'foreach' VARIABLE 'in' expression 'do' commands 'od'
        -> ^(FOREACH VARIABLE expression commands)
    ;

vars
    : VARIABLE (',' VARIABLE)* -> ^(VARS VARIABLE+)
    ;

exprs
    : expression (',' expression)* -> ^(EXPRS expression+)
    ;

expression
    : e1=exprBase ('=?' e2=exprBase -> ^(EQ $e1 $e2) | -> $e1)
    ;

exprBase
    : 'nil' -> ^(NIL)
    | VARIABLE
    | SYMBOL
    | '(' 'cons' lexpr ')' -> ^(CONS lexpr?)
    | '(' 'list' lexpr ')' -> ^(LIST lexpr?)
    | '(' 'hd' exprBase ')' -> ^(HD exprBase)
    | '(' 'tl' exprBase ')' -> ^(TL exprBase)
    | '(' SYMBOL lexpr ')' -> ^(CALL SYMBOL lexpr?)
    ;

lexpr
    : exprBase*
    ;

// ============================================================================
// Regles lexicales
// ============================================================================

VARIABLE
    : ('A'..'Z') ('A'..'Z' | 'a'..'z' | '0'..'9')* ('!' | '?')?
    ;

SYMBOL
    : ('a'..'z') ('A'..'Z' | 'a'..'z' | '0'..'9')* ('!' | '?')?
    ;

COMMENT
    : '//' ~('\r' | '\n')* { $channel = HIDDEN; }
    ;

WS
    : (' ' | '\t' | '\r' | '\n')+ { $channel = HIDDEN; }
    ;
