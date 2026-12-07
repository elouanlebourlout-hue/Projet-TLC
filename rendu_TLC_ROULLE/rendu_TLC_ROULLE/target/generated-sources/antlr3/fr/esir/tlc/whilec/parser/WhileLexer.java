// $ANTLR 3.5.3 fr\\esir\\tlc\\whilec\\parser\\While.g 2026-12-07 15:20:12

    package fr.esir.tlc.whilec.parser;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class WhileLexer extends Lexer {
	public static final int EOF=-1;
	public static final int T__28=28;
	public static final int T__29=29;
	public static final int T__30=30;
	public static final int T__31=31;
	public static final int T__32=32;
	public static final int T__33=33;
	public static final int T__34=34;
	public static final int T__35=35;
	public static final int T__36=36;
	public static final int T__37=37;
	public static final int T__38=38;
	public static final int T__39=39;
	public static final int T__40=40;
	public static final int T__41=41;
	public static final int T__42=42;
	public static final int T__43=43;
	public static final int T__44=44;
	public static final int T__45=45;
	public static final int T__46=46;
	public static final int T__47=47;
	public static final int T__48=48;
	public static final int T__49=49;
	public static final int T__50=50;
	public static final int T__51=51;
	public static final int T__52=52;
	public static final int T__53=53;
	public static final int T__54=54;
	public static final int ASSIGN=4;
	public static final int CALL=5;
	public static final int COMMANDS=6;
	public static final int COMMENT=7;
	public static final int CONS=8;
	public static final int EQ=9;
	public static final int EXPRS=10;
	public static final int FOR=11;
	public static final int FOREACH=12;
	public static final int FUNC=13;
	public static final int HD=14;
	public static final int IF=15;
	public static final int INPUT=16;
	public static final int LIST=17;
	public static final int NIL=18;
	public static final int NOP=19;
	public static final int OUTPUT=20;
	public static final int PROGRAM=21;
	public static final int SYMBOL=22;
	public static final int TL=23;
	public static final int VARIABLE=24;
	public static final int VARS=25;
	public static final int WHILE=26;
	public static final int WS=27;

	    private boolean hasLexerError = false;

	    @Override
	    public void reportError(RecognitionException e) {
	        hasLexerError = true;
	        super.reportError(e);
	    }

	    public boolean hasLexerError() {
	        return hasLexerError;
	    }


	// delegates
	// delegators
	public Lexer[] getDelegates() {
		return new Lexer[] {};
	}

	public WhileLexer() {} 
	public WhileLexer(CharStream input) {
		this(input, new RecognizerSharedState());
	}
	public WhileLexer(CharStream input, RecognizerSharedState state) {
		super(input,state);
	}
	@Override public String getGrammarFileName() { return "fr\\esir\\tlc\\whilec\\parser\\While.g"; }

	// $ANTLR start "T__28"
	public final void mT__28() throws RecognitionException {
		try {
			int _type = T__28;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:24:7: ( '%' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:24:9: '%'
			{
			match('%'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__28"

	// $ANTLR start "T__29"
	public final void mT__29() throws RecognitionException {
		try {
			int _type = T__29;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:25:7: ( '(' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:25:9: '('
			{
			match('('); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__29"

	// $ANTLR start "T__30"
	public final void mT__30() throws RecognitionException {
		try {
			int _type = T__30;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:26:7: ( ')' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:26:9: ')'
			{
			match(')'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__30"

	// $ANTLR start "T__31"
	public final void mT__31() throws RecognitionException {
		try {
			int _type = T__31;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:27:7: ( ',' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:27:9: ','
			{
			match(','); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__31"

	// $ANTLR start "T__32"
	public final void mT__32() throws RecognitionException {
		try {
			int _type = T__32;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:28:7: ( ':' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:28:9: ':'
			{
			match(':'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__32"

	// $ANTLR start "T__33"
	public final void mT__33() throws RecognitionException {
		try {
			int _type = T__33;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:29:7: ( ':=' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:29:9: ':='
			{
			match(":="); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__33"

	// $ANTLR start "T__34"
	public final void mT__34() throws RecognitionException {
		try {
			int _type = T__34;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:30:7: ( ';' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:30:9: ';'
			{
			match(';'); 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__34"

	// $ANTLR start "T__35"
	public final void mT__35() throws RecognitionException {
		try {
			int _type = T__35;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:31:7: ( '=?' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:31:9: '=?'
			{
			match("=?"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__35"

	// $ANTLR start "T__36"
	public final void mT__36() throws RecognitionException {
		try {
			int _type = T__36;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:32:7: ( 'cons' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:32:9: 'cons'
			{
			match("cons"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__36"

	// $ANTLR start "T__37"
	public final void mT__37() throws RecognitionException {
		try {
			int _type = T__37;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:33:7: ( 'do' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:33:9: 'do'
			{
			match("do"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__37"

	// $ANTLR start "T__38"
	public final void mT__38() throws RecognitionException {
		try {
			int _type = T__38;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:34:7: ( 'else' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:34:9: 'else'
			{
			match("else"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__38"

	// $ANTLR start "T__39"
	public final void mT__39() throws RecognitionException {
		try {
			int _type = T__39;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:35:7: ( 'fi' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:35:9: 'fi'
			{
			match("fi"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__39"

	// $ANTLR start "T__40"
	public final void mT__40() throws RecognitionException {
		try {
			int _type = T__40;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:36:7: ( 'for' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:36:9: 'for'
			{
			match("for"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__40"

	// $ANTLR start "T__41"
	public final void mT__41() throws RecognitionException {
		try {
			int _type = T__41;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:37:7: ( 'foreach' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:37:9: 'foreach'
			{
			match("foreach"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__41"

	// $ANTLR start "T__42"
	public final void mT__42() throws RecognitionException {
		try {
			int _type = T__42;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:38:7: ( 'function' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:38:9: 'function'
			{
			match("function"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__42"

	// $ANTLR start "T__43"
	public final void mT__43() throws RecognitionException {
		try {
			int _type = T__43;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:39:7: ( 'hd' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:39:9: 'hd'
			{
			match("hd"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__43"

	// $ANTLR start "T__44"
	public final void mT__44() throws RecognitionException {
		try {
			int _type = T__44;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:40:7: ( 'if' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:40:9: 'if'
			{
			match("if"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__44"

	// $ANTLR start "T__45"
	public final void mT__45() throws RecognitionException {
		try {
			int _type = T__45;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:41:7: ( 'in' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:41:9: 'in'
			{
			match("in"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__45"

	// $ANTLR start "T__46"
	public final void mT__46() throws RecognitionException {
		try {
			int _type = T__46;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:42:7: ( 'list' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:42:9: 'list'
			{
			match("list"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__46"

	// $ANTLR start "T__47"
	public final void mT__47() throws RecognitionException {
		try {
			int _type = T__47;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:43:7: ( 'nil' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:43:9: 'nil'
			{
			match("nil"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__47"

	// $ANTLR start "T__48"
	public final void mT__48() throws RecognitionException {
		try {
			int _type = T__48;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:44:7: ( 'nop' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:44:9: 'nop'
			{
			match("nop"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__48"

	// $ANTLR start "T__49"
	public final void mT__49() throws RecognitionException {
		try {
			int _type = T__49;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:45:7: ( 'od' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:45:9: 'od'
			{
			match("od"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__49"

	// $ANTLR start "T__50"
	public final void mT__50() throws RecognitionException {
		try {
			int _type = T__50;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:46:7: ( 'read' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:46:9: 'read'
			{
			match("read"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__50"

	// $ANTLR start "T__51"
	public final void mT__51() throws RecognitionException {
		try {
			int _type = T__51;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:47:7: ( 'then' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:47:9: 'then'
			{
			match("then"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__51"

	// $ANTLR start "T__52"
	public final void mT__52() throws RecognitionException {
		try {
			int _type = T__52;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:48:7: ( 'tl' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:48:9: 'tl'
			{
			match("tl"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__52"

	// $ANTLR start "T__53"
	public final void mT__53() throws RecognitionException {
		try {
			int _type = T__53;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:49:7: ( 'while' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:49:9: 'while'
			{
			match("while"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__53"

	// $ANTLR start "T__54"
	public final void mT__54() throws RecognitionException {
		try {
			int _type = T__54;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:50:7: ( 'write' )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:50:9: 'write'
			{
			match("write"); 

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "T__54"

	// $ANTLR start "VARIABLE"
	public final void mVARIABLE() throws RecognitionException {
		try {
			int _type = VARIABLE;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:147:5: ( ( 'A' .. 'Z' ) ( 'A' .. 'Z' | 'a' .. 'z' | '0' .. '9' )* ( '!' | '?' )? )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:147:7: ( 'A' .. 'Z' ) ( 'A' .. 'Z' | 'a' .. 'z' | '0' .. '9' )* ( '!' | '?' )?
			{
			if ( (input.LA(1) >= 'A' && input.LA(1) <= 'Z') ) {
				input.consume();
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				recover(mse);
				throw mse;
			}
			// fr\\esir\\tlc\\whilec\\parser\\While.g:147:18: ( 'A' .. 'Z' | 'a' .. 'z' | '0' .. '9' )*
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( ((LA1_0 >= '0' && LA1_0 <= '9')||(LA1_0 >= 'A' && LA1_0 <= 'Z')||(LA1_0 >= 'a' && LA1_0 <= 'z')) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:
					{
					if ( (input.LA(1) >= '0' && input.LA(1) <= '9')||(input.LA(1) >= 'A' && input.LA(1) <= 'Z')||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

				default :
					break loop1;
				}
			}

			// fr\\esir\\tlc\\whilec\\parser\\While.g:147:52: ( '!' | '?' )?
			int alt2=2;
			int LA2_0 = input.LA(1);
			if ( (LA2_0=='!'||LA2_0=='?') ) {
				alt2=1;
			}
			switch (alt2) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:
					{
					if ( input.LA(1)=='!'||input.LA(1)=='?' ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

			}

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "VARIABLE"

	// $ANTLR start "SYMBOL"
	public final void mSYMBOL() throws RecognitionException {
		try {
			int _type = SYMBOL;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:151:5: ( ( 'a' .. 'z' ) ( 'A' .. 'Z' | 'a' .. 'z' | '0' .. '9' )* ( '!' | '?' )? )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:151:7: ( 'a' .. 'z' ) ( 'A' .. 'Z' | 'a' .. 'z' | '0' .. '9' )* ( '!' | '?' )?
			{
			if ( (input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
				input.consume();
			}
			else {
				MismatchedSetException mse = new MismatchedSetException(null,input);
				recover(mse);
				throw mse;
			}
			// fr\\esir\\tlc\\whilec\\parser\\While.g:151:18: ( 'A' .. 'Z' | 'a' .. 'z' | '0' .. '9' )*
			loop3:
			while (true) {
				int alt3=2;
				int LA3_0 = input.LA(1);
				if ( ((LA3_0 >= '0' && LA3_0 <= '9')||(LA3_0 >= 'A' && LA3_0 <= 'Z')||(LA3_0 >= 'a' && LA3_0 <= 'z')) ) {
					alt3=1;
				}

				switch (alt3) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:
					{
					if ( (input.LA(1) >= '0' && input.LA(1) <= '9')||(input.LA(1) >= 'A' && input.LA(1) <= 'Z')||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

				default :
					break loop3;
				}
			}

			// fr\\esir\\tlc\\whilec\\parser\\While.g:151:52: ( '!' | '?' )?
			int alt4=2;
			int LA4_0 = input.LA(1);
			if ( (LA4_0=='!'||LA4_0=='?') ) {
				alt4=1;
			}
			switch (alt4) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:
					{
					if ( input.LA(1)=='!'||input.LA(1)=='?' ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

			}

			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "SYMBOL"

	// $ANTLR start "COMMENT"
	public final void mCOMMENT() throws RecognitionException {
		try {
			int _type = COMMENT;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:155:5: ( '//' (~ ( '\\r' | '\\n' ) )* )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:155:7: '//' (~ ( '\\r' | '\\n' ) )*
			{
			match("//"); 

			// fr\\esir\\tlc\\whilec\\parser\\While.g:155:12: (~ ( '\\r' | '\\n' ) )*
			loop5:
			while (true) {
				int alt5=2;
				int LA5_0 = input.LA(1);
				if ( ((LA5_0 >= '\u0000' && LA5_0 <= '\t')||(LA5_0 >= '\u000B' && LA5_0 <= '\f')||(LA5_0 >= '\u000E' && LA5_0 <= '\uFFFF')) ) {
					alt5=1;
				}

				switch (alt5) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:
					{
					if ( (input.LA(1) >= '\u0000' && input.LA(1) <= '\t')||(input.LA(1) >= '\u000B' && input.LA(1) <= '\f')||(input.LA(1) >= '\u000E' && input.LA(1) <= '\uFFFF') ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

				default :
					break loop5;
				}
			}

			 _channel = HIDDEN; 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "COMMENT"

	// $ANTLR start "WS"
	public final void mWS() throws RecognitionException {
		try {
			int _type = WS;
			int _channel = DEFAULT_TOKEN_CHANNEL;
			// fr\\esir\\tlc\\whilec\\parser\\While.g:159:5: ( ( ' ' | '\\t' | '\\r' | '\\n' )+ )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:159:7: ( ' ' | '\\t' | '\\r' | '\\n' )+
			{
			// fr\\esir\\tlc\\whilec\\parser\\While.g:159:7: ( ' ' | '\\t' | '\\r' | '\\n' )+
			int cnt6=0;
			loop6:
			while (true) {
				int alt6=2;
				int LA6_0 = input.LA(1);
				if ( ((LA6_0 >= '\t' && LA6_0 <= '\n')||LA6_0=='\r'||LA6_0==' ') ) {
					alt6=1;
				}

				switch (alt6) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:
					{
					if ( (input.LA(1) >= '\t' && input.LA(1) <= '\n')||input.LA(1)=='\r'||input.LA(1)==' ' ) {
						input.consume();
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						recover(mse);
						throw mse;
					}
					}
					break;

				default :
					if ( cnt6 >= 1 ) break loop6;
					EarlyExitException eee = new EarlyExitException(6, input);
					throw eee;
				}
				cnt6++;
			}

			 _channel = HIDDEN; 
			}

			state.type = _type;
			state.channel = _channel;
		}
		finally {
			// do for sure before leaving
		}
	}
	// $ANTLR end "WS"

	@Override
	public void mTokens() throws RecognitionException {
		// fr\\esir\\tlc\\whilec\\parser\\While.g:1:8: ( T__28 | T__29 | T__30 | T__31 | T__32 | T__33 | T__34 | T__35 | T__36 | T__37 | T__38 | T__39 | T__40 | T__41 | T__42 | T__43 | T__44 | T__45 | T__46 | T__47 | T__48 | T__49 | T__50 | T__51 | T__52 | T__53 | T__54 | VARIABLE | SYMBOL | COMMENT | WS )
		int alt7=31;
		alt7 = dfa7.predict(input);
		switch (alt7) {
			case 1 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:10: T__28
				{
				mT__28(); 

				}
				break;
			case 2 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:16: T__29
				{
				mT__29(); 

				}
				break;
			case 3 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:22: T__30
				{
				mT__30(); 

				}
				break;
			case 4 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:28: T__31
				{
				mT__31(); 

				}
				break;
			case 5 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:34: T__32
				{
				mT__32(); 

				}
				break;
			case 6 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:40: T__33
				{
				mT__33(); 

				}
				break;
			case 7 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:46: T__34
				{
				mT__34(); 

				}
				break;
			case 8 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:52: T__35
				{
				mT__35(); 

				}
				break;
			case 9 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:58: T__36
				{
				mT__36(); 

				}
				break;
			case 10 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:64: T__37
				{
				mT__37(); 

				}
				break;
			case 11 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:70: T__38
				{
				mT__38(); 

				}
				break;
			case 12 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:76: T__39
				{
				mT__39(); 

				}
				break;
			case 13 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:82: T__40
				{
				mT__40(); 

				}
				break;
			case 14 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:88: T__41
				{
				mT__41(); 

				}
				break;
			case 15 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:94: T__42
				{
				mT__42(); 

				}
				break;
			case 16 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:100: T__43
				{
				mT__43(); 

				}
				break;
			case 17 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:106: T__44
				{
				mT__44(); 

				}
				break;
			case 18 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:112: T__45
				{
				mT__45(); 

				}
				break;
			case 19 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:118: T__46
				{
				mT__46(); 

				}
				break;
			case 20 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:124: T__47
				{
				mT__47(); 

				}
				break;
			case 21 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:130: T__48
				{
				mT__48(); 

				}
				break;
			case 22 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:136: T__49
				{
				mT__49(); 

				}
				break;
			case 23 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:142: T__50
				{
				mT__50(); 

				}
				break;
			case 24 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:148: T__51
				{
				mT__51(); 

				}
				break;
			case 25 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:154: T__52
				{
				mT__52(); 

				}
				break;
			case 26 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:160: T__53
				{
				mT__53(); 

				}
				break;
			case 27 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:166: T__54
				{
				mT__54(); 

				}
				break;
			case 28 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:172: VARIABLE
				{
				mVARIABLE(); 

				}
				break;
			case 29 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:181: SYMBOL
				{
				mSYMBOL(); 

				}
				break;
			case 30 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:188: COMMENT
				{
				mCOMMENT(); 

				}
				break;
			case 31 :
				// fr\\esir\\tlc\\whilec\\parser\\While.g:1:196: WS
				{
				mWS(); 

				}
				break;

		}
	}


	protected DFA7 dfa7 = new DFA7(this);
	static final String DFA7_eotS =
		"\5\uffff\1\31\2\uffff\14\25\6\uffff\1\25\1\55\1\25\1\57\2\25\1\62\1\63"+
		"\1\64\3\25\1\70\2\25\1\73\3\25\1\uffff\1\25\1\uffff\1\101\1\25\3\uffff"+
		"\1\25\1\104\1\105\1\uffff\2\25\1\uffff\2\25\1\112\1\113\1\25\1\uffff\1"+
		"\25\1\116\2\uffff\1\117\1\120\2\25\2\uffff\2\25\3\uffff\1\125\1\126\2"+
		"\25\2\uffff\1\131\1\25\1\uffff\1\133\1\uffff";
	static final String DFA7_eofS =
		"\134\uffff";
	static final String DFA7_minS =
		"\1\11\4\uffff\1\75\2\uffff\2\157\1\154\1\151\1\144\1\146\2\151\1\144\1"+
		"\145\2\150\6\uffff\1\156\1\41\1\163\1\41\1\162\1\156\3\41\1\163\1\154"+
		"\1\160\1\41\1\141\1\145\1\41\2\151\1\163\1\uffff\1\145\1\uffff\1\41\1"+
		"\143\3\uffff\1\164\2\41\1\uffff\1\144\1\156\1\uffff\1\154\1\164\2\41\1"+
		"\141\1\uffff\1\164\1\41\2\uffff\2\41\2\145\2\uffff\1\143\1\151\3\uffff"+
		"\2\41\1\150\1\157\2\uffff\1\41\1\156\1\uffff\1\41\1\uffff";
	static final String DFA7_maxS =
		"\1\172\4\uffff\1\75\2\uffff\2\157\1\154\1\165\1\144\1\156\1\151\1\157"+
		"\1\144\1\145\1\154\1\162\6\uffff\1\156\1\172\1\163\1\172\1\162\1\156\3"+
		"\172\1\163\1\154\1\160\1\172\1\141\1\145\1\172\2\151\1\163\1\uffff\1\145"+
		"\1\uffff\1\172\1\143\3\uffff\1\164\2\172\1\uffff\1\144\1\156\1\uffff\1"+
		"\154\1\164\2\172\1\141\1\uffff\1\164\1\172\2\uffff\2\172\2\145\2\uffff"+
		"\1\143\1\151\3\uffff\2\172\1\150\1\157\2\uffff\1\172\1\156\1\uffff\1\172"+
		"\1\uffff";
	static final String DFA7_acceptS =
		"\1\uffff\1\1\1\2\1\3\1\4\1\uffff\1\7\1\10\14\uffff\1\34\1\35\1\36\1\37"+
		"\1\6\1\5\23\uffff\1\12\1\uffff\1\14\2\uffff\1\20\1\21\1\22\3\uffff\1\26"+
		"\2\uffff\1\31\5\uffff\1\15\2\uffff\1\24\1\25\4\uffff\1\11\1\13\2\uffff"+
		"\1\23\1\27\1\30\4\uffff\1\32\1\33\2\uffff\1\16\1\uffff\1\17";
	static final String DFA7_specialS =
		"\134\uffff}>";
	static final String[] DFA7_transitionS = {
			"\2\27\2\uffff\1\27\22\uffff\1\27\4\uffff\1\1\2\uffff\1\2\1\3\2\uffff"+
			"\1\4\2\uffff\1\26\12\uffff\1\5\1\6\1\uffff\1\7\3\uffff\32\24\6\uffff"+
			"\2\25\1\10\1\11\1\12\1\13\1\25\1\14\1\15\2\25\1\16\1\25\1\17\1\20\2\25"+
			"\1\21\1\25\1\22\2\25\1\23\3\25",
			"",
			"",
			"",
			"",
			"\1\30",
			"",
			"",
			"\1\32",
			"\1\33",
			"\1\34",
			"\1\35\5\uffff\1\36\5\uffff\1\37",
			"\1\40",
			"\1\41\7\uffff\1\42",
			"\1\43",
			"\1\44\5\uffff\1\45",
			"\1\46",
			"\1\47",
			"\1\50\3\uffff\1\51",
			"\1\52\11\uffff\1\53",
			"",
			"",
			"",
			"",
			"",
			"",
			"\1\54",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\56",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\60",
			"\1\61",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\65",
			"\1\66",
			"\1\67",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\71",
			"\1\72",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\74",
			"\1\75",
			"\1\76",
			"",
			"\1\77",
			"",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\4\25\1\100\25"+
			"\25",
			"\1\102",
			"",
			"",
			"",
			"\1\103",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"",
			"\1\106",
			"\1\107",
			"",
			"\1\110",
			"\1\111",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\114",
			"",
			"\1\115",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"",
			"",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\121",
			"\1\122",
			"",
			"",
			"\1\123",
			"\1\124",
			"",
			"",
			"",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\127",
			"\1\130",
			"",
			"",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			"\1\132",
			"",
			"\1\25\16\uffff\12\25\5\uffff\1\25\1\uffff\32\25\6\uffff\32\25",
			""
	};

	static final short[] DFA7_eot = DFA.unpackEncodedString(DFA7_eotS);
	static final short[] DFA7_eof = DFA.unpackEncodedString(DFA7_eofS);
	static final char[] DFA7_min = DFA.unpackEncodedStringToUnsignedChars(DFA7_minS);
	static final char[] DFA7_max = DFA.unpackEncodedStringToUnsignedChars(DFA7_maxS);
	static final short[] DFA7_accept = DFA.unpackEncodedString(DFA7_acceptS);
	static final short[] DFA7_special = DFA.unpackEncodedString(DFA7_specialS);
	static final short[][] DFA7_transition;

	static {
		int numStates = DFA7_transitionS.length;
		DFA7_transition = new short[numStates][];
		for (int i=0; i<numStates; i++) {
			DFA7_transition[i] = DFA.unpackEncodedString(DFA7_transitionS[i]);
		}
	}

	protected class DFA7 extends DFA {

		public DFA7(BaseRecognizer recognizer) {
			this.recognizer = recognizer;
			this.decisionNumber = 7;
			this.eot = DFA7_eot;
			this.eof = DFA7_eof;
			this.min = DFA7_min;
			this.max = DFA7_max;
			this.accept = DFA7_accept;
			this.special = DFA7_special;
			this.transition = DFA7_transition;
		}
		@Override
		public String getDescription() {
			return "1:1: Tokens : ( T__28 | T__29 | T__30 | T__31 | T__32 | T__33 | T__34 | T__35 | T__36 | T__37 | T__38 | T__39 | T__40 | T__41 | T__42 | T__43 | T__44 | T__45 | T__46 | T__47 | T__48 | T__49 | T__50 | T__51 | T__52 | T__53 | T__54 | VARIABLE | SYMBOL | COMMENT | WS );";
		}
	}

}
