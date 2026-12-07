// $ANTLR 3.5.3 fr\\esir\\tlc\\whilec\\parser\\While.g 2026-12-07 15:20:12

    package fr.esir.tlc.whilec.parser;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

import org.antlr.runtime.tree.*;


@SuppressWarnings("all")
public class WhileParser extends Parser {
	public static final String[] tokenNames = new String[] {
		"<invalid>", "<EOR>", "<DOWN>", "<UP>", "ASSIGN", "CALL", "COMMANDS", 
		"COMMENT", "CONS", "EQ", "EXPRS", "FOR", "FOREACH", "FUNC", "HD", "IF", 
		"INPUT", "LIST", "NIL", "NOP", "OUTPUT", "PROGRAM", "SYMBOL", "TL", "VARIABLE", 
		"VARS", "WHILE", "WS", "'%'", "'('", "')'", "','", "':'", "':='", "';'", 
		"'=?'", "'cons'", "'do'", "'else'", "'fi'", "'for'", "'foreach'", "'function'", 
		"'hd'", "'if'", "'in'", "'list'", "'nil'", "'nop'", "'od'", "'read'", 
		"'then'", "'tl'", "'while'", "'write'"
	};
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

	// delegates
	public Parser[] getDelegates() {
		return new Parser[] {};
	}

	// delegators


	public WhileParser(TokenStream input) {
		this(input, new RecognizerSharedState());
	}
	public WhileParser(TokenStream input, RecognizerSharedState state) {
		super(input, state);
	}

	protected TreeAdaptor adaptor = new CommonTreeAdaptor();

	public void setTreeAdaptor(TreeAdaptor adaptor) {
		this.adaptor = adaptor;
	}
	public TreeAdaptor getTreeAdaptor() {
		return adaptor;
	}
	@Override public String[] getTokenNames() { return WhileParser.tokenNames; }
	@Override public String getGrammarFileName() { return "fr\\esir\\tlc\\whilec\\parser\\While.g"; }


	    private boolean hasSyntaxError = false;

	    @Override
	    public void reportError(RecognitionException e) {
	        hasSyntaxError = true;
	        super.reportError(e);
	    }

	    public boolean hasSyntaxError() {
	        return hasSyntaxError;
	    }


	public static class program_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "program"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:74:1: program : ( function )+ EOF -> ^( PROGRAM ( function )+ ) ;
	public final WhileParser.program_return program() throws RecognitionException {
		WhileParser.program_return retval = new WhileParser.program_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token EOF2=null;
		ParserRuleReturnScope function1 =null;

		CommonTree EOF2_tree=null;
		RewriteRuleTokenStream stream_EOF=new RewriteRuleTokenStream(adaptor,"token EOF");
		RewriteRuleSubtreeStream stream_function=new RewriteRuleSubtreeStream(adaptor,"rule function");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:75:5: ( ( function )+ EOF -> ^( PROGRAM ( function )+ ) )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:75:7: ( function )+ EOF
			{
			// fr\\esir\\tlc\\whilec\\parser\\While.g:75:7: ( function )+
			int cnt1=0;
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( (LA1_0==42) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:75:7: function
					{
					pushFollow(FOLLOW_function_in_program253);
					function1=function();
					state._fsp--;

					stream_function.add(function1.getTree());
					}
					break;

				default :
					if ( cnt1 >= 1 ) break loop1;
					EarlyExitException eee = new EarlyExitException(1, input);
					throw eee;
				}
				cnt1++;
			}

			EOF2=(Token)match(input,EOF,FOLLOW_EOF_in_program256);  
			stream_EOF.add(EOF2);


			// AST REWRITE
			// elements: function
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 75:21: -> ^( PROGRAM ( function )+ )
			{
				// fr\\esir\\tlc\\whilec\\parser\\While.g:75:24: ^( PROGRAM ( function )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(PROGRAM, "PROGRAM"), root_1);
				if ( !(stream_function.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_function.hasNext() ) {
					adaptor.addChild(root_1, stream_function.nextTree());
				}
				stream_function.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "program"


	public static class function_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "function"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:78:1: function : 'function' SYMBOL ':' definition -> ^( FUNC SYMBOL definition ) ;
	public final WhileParser.function_return function() throws RecognitionException {
		WhileParser.function_return retval = new WhileParser.function_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token string_literal3=null;
		Token SYMBOL4=null;
		Token char_literal5=null;
		ParserRuleReturnScope definition6 =null;

		CommonTree string_literal3_tree=null;
		CommonTree SYMBOL4_tree=null;
		CommonTree char_literal5_tree=null;
		RewriteRuleTokenStream stream_SYMBOL=new RewriteRuleTokenStream(adaptor,"token SYMBOL");
		RewriteRuleTokenStream stream_42=new RewriteRuleTokenStream(adaptor,"token 42");
		RewriteRuleTokenStream stream_32=new RewriteRuleTokenStream(adaptor,"token 32");
		RewriteRuleSubtreeStream stream_definition=new RewriteRuleSubtreeStream(adaptor,"rule definition");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:79:5: ( 'function' SYMBOL ':' definition -> ^( FUNC SYMBOL definition ) )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:79:7: 'function' SYMBOL ':' definition
			{
			string_literal3=(Token)match(input,42,FOLLOW_42_in_function282);  
			stream_42.add(string_literal3);

			SYMBOL4=(Token)match(input,SYMBOL,FOLLOW_SYMBOL_in_function284);  
			stream_SYMBOL.add(SYMBOL4);

			char_literal5=(Token)match(input,32,FOLLOW_32_in_function286);  
			stream_32.add(char_literal5);

			pushFollow(FOLLOW_definition_in_function288);
			definition6=definition();
			state._fsp--;

			stream_definition.add(definition6.getTree());

			// AST REWRITE
			// elements: definition, SYMBOL
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 79:40: -> ^( FUNC SYMBOL definition )
			{
				// fr\\esir\\tlc\\whilec\\parser\\While.g:79:43: ^( FUNC SYMBOL definition )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(FUNC, "FUNC"), root_1);
				adaptor.addChild(root_1, stream_SYMBOL.nextNode());
				adaptor.addChild(root_1, stream_definition.nextTree());
				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "function"


	public static class definition_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "definition"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:82:1: definition : 'read' input '%' commands '%' 'write' output -> input commands output ;
	public final WhileParser.definition_return definition() throws RecognitionException {
		WhileParser.definition_return retval = new WhileParser.definition_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token string_literal7=null;
		Token char_literal9=null;
		Token char_literal11=null;
		Token string_literal12=null;
		ParserRuleReturnScope input8 =null;
		ParserRuleReturnScope commands10 =null;
		ParserRuleReturnScope output13 =null;

		CommonTree string_literal7_tree=null;
		CommonTree char_literal9_tree=null;
		CommonTree char_literal11_tree=null;
		CommonTree string_literal12_tree=null;
		RewriteRuleTokenStream stream_28=new RewriteRuleTokenStream(adaptor,"token 28");
		RewriteRuleTokenStream stream_50=new RewriteRuleTokenStream(adaptor,"token 50");
		RewriteRuleTokenStream stream_54=new RewriteRuleTokenStream(adaptor,"token 54");
		RewriteRuleSubtreeStream stream_output=new RewriteRuleSubtreeStream(adaptor,"rule output");
		RewriteRuleSubtreeStream stream_input=new RewriteRuleSubtreeStream(adaptor,"rule input");
		RewriteRuleSubtreeStream stream_commands=new RewriteRuleSubtreeStream(adaptor,"rule commands");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:83:5: ( 'read' input '%' commands '%' 'write' output -> input commands output )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:83:7: 'read' input '%' commands '%' 'write' output
			{
			string_literal7=(Token)match(input,50,FOLLOW_50_in_definition315);  
			stream_50.add(string_literal7);

			pushFollow(FOLLOW_input_in_definition317);
			input8=input();
			state._fsp--;

			stream_input.add(input8.getTree());
			char_literal9=(Token)match(input,28,FOLLOW_28_in_definition319);  
			stream_28.add(char_literal9);

			pushFollow(FOLLOW_commands_in_definition321);
			commands10=commands();
			state._fsp--;

			stream_commands.add(commands10.getTree());
			char_literal11=(Token)match(input,28,FOLLOW_28_in_definition323);  
			stream_28.add(char_literal11);

			string_literal12=(Token)match(input,54,FOLLOW_54_in_definition325);  
			stream_54.add(string_literal12);

			pushFollow(FOLLOW_output_in_definition327);
			output13=output();
			state._fsp--;

			stream_output.add(output13.getTree());

			// AST REWRITE
			// elements: input, output, commands
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 83:52: -> input commands output
			{
				adaptor.addChild(root_0, stream_input.nextTree());
				adaptor.addChild(root_0, stream_commands.nextTree());
				adaptor.addChild(root_0, stream_output.nextTree());
			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "definition"


	public static class input_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "input"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:86:1: input : ( inputSub )? -> ^( INPUT ( inputSub )? ) ;
	public final WhileParser.input_return input() throws RecognitionException {
		WhileParser.input_return retval = new WhileParser.input_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		ParserRuleReturnScope inputSub14 =null;

		RewriteRuleSubtreeStream stream_inputSub=new RewriteRuleSubtreeStream(adaptor,"rule inputSub");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:87:5: ( ( inputSub )? -> ^( INPUT ( inputSub )? ) )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:87:7: ( inputSub )?
			{
			// fr\\esir\\tlc\\whilec\\parser\\While.g:87:7: ( inputSub )?
			int alt2=2;
			int LA2_0 = input.LA(1);
			if ( (LA2_0==VARIABLE) ) {
				alt2=1;
			}
			switch (alt2) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:87:7: inputSub
					{
					pushFollow(FOLLOW_inputSub_in_input352);
					inputSub14=inputSub();
					state._fsp--;

					stream_inputSub.add(inputSub14.getTree());
					}
					break;

			}


			// AST REWRITE
			// elements: inputSub
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 87:17: -> ^( INPUT ( inputSub )? )
			{
				// fr\\esir\\tlc\\whilec\\parser\\While.g:87:20: ^( INPUT ( inputSub )? )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(INPUT, "INPUT"), root_1);
				// fr\\esir\\tlc\\whilec\\parser\\While.g:87:28: ( inputSub )?
				if ( stream_inputSub.hasNext() ) {
					adaptor.addChild(root_1, stream_inputSub.nextTree());
				}
				stream_inputSub.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "input"


	public static class inputSub_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "inputSub"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:90:1: inputSub : VARIABLE ( ',' ! VARIABLE )* ;
	public final WhileParser.inputSub_return inputSub() throws RecognitionException {
		WhileParser.inputSub_return retval = new WhileParser.inputSub_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token VARIABLE15=null;
		Token char_literal16=null;
		Token VARIABLE17=null;

		CommonTree VARIABLE15_tree=null;
		CommonTree char_literal16_tree=null;
		CommonTree VARIABLE17_tree=null;

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:91:5: ( VARIABLE ( ',' ! VARIABLE )* )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:91:7: VARIABLE ( ',' ! VARIABLE )*
			{
			root_0 = (CommonTree)adaptor.nil();


			VARIABLE15=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_inputSub379); 
			VARIABLE15_tree = (CommonTree)adaptor.create(VARIABLE15);
			adaptor.addChild(root_0, VARIABLE15_tree);

			// fr\\esir\\tlc\\whilec\\parser\\While.g:91:16: ( ',' ! VARIABLE )*
			loop3:
			while (true) {
				int alt3=2;
				int LA3_0 = input.LA(1);
				if ( (LA3_0==31) ) {
					alt3=1;
				}

				switch (alt3) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:91:17: ',' ! VARIABLE
					{
					char_literal16=(Token)match(input,31,FOLLOW_31_in_inputSub382); 
					VARIABLE17=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_inputSub385); 
					VARIABLE17_tree = (CommonTree)adaptor.create(VARIABLE17);
					adaptor.addChild(root_0, VARIABLE17_tree);

					}
					break;

				default :
					break loop3;
				}
			}

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "inputSub"


	public static class output_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "output"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:94:1: output : VARIABLE ( ',' VARIABLE )* -> ^( OUTPUT ( VARIABLE )+ ) ;
	public final WhileParser.output_return output() throws RecognitionException {
		WhileParser.output_return retval = new WhileParser.output_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token VARIABLE18=null;
		Token char_literal19=null;
		Token VARIABLE20=null;

		CommonTree VARIABLE18_tree=null;
		CommonTree char_literal19_tree=null;
		CommonTree VARIABLE20_tree=null;
		RewriteRuleTokenStream stream_VARIABLE=new RewriteRuleTokenStream(adaptor,"token VARIABLE");
		RewriteRuleTokenStream stream_31=new RewriteRuleTokenStream(adaptor,"token 31");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:95:5: ( VARIABLE ( ',' VARIABLE )* -> ^( OUTPUT ( VARIABLE )+ ) )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:95:7: VARIABLE ( ',' VARIABLE )*
			{
			VARIABLE18=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_output404);  
			stream_VARIABLE.add(VARIABLE18);

			// fr\\esir\\tlc\\whilec\\parser\\While.g:95:16: ( ',' VARIABLE )*
			loop4:
			while (true) {
				int alt4=2;
				int LA4_0 = input.LA(1);
				if ( (LA4_0==31) ) {
					alt4=1;
				}

				switch (alt4) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:95:17: ',' VARIABLE
					{
					char_literal19=(Token)match(input,31,FOLLOW_31_in_output407);  
					stream_31.add(char_literal19);

					VARIABLE20=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_output409);  
					stream_VARIABLE.add(VARIABLE20);

					}
					break;

				default :
					break loop4;
				}
			}


			// AST REWRITE
			// elements: VARIABLE
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 95:32: -> ^( OUTPUT ( VARIABLE )+ )
			{
				// fr\\esir\\tlc\\whilec\\parser\\While.g:95:35: ^( OUTPUT ( VARIABLE )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(OUTPUT, "OUTPUT"), root_1);
				if ( !(stream_VARIABLE.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_VARIABLE.hasNext() ) {
					adaptor.addChild(root_1, stream_VARIABLE.nextNode());
				}
				stream_VARIABLE.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "output"


	public static class commands_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "commands"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:98:1: commands : command ( ';' command )* -> ^( COMMANDS ( command )+ ) ;
	public final WhileParser.commands_return commands() throws RecognitionException {
		WhileParser.commands_return retval = new WhileParser.commands_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token char_literal22=null;
		ParserRuleReturnScope command21 =null;
		ParserRuleReturnScope command23 =null;

		CommonTree char_literal22_tree=null;
		RewriteRuleTokenStream stream_34=new RewriteRuleTokenStream(adaptor,"token 34");
		RewriteRuleSubtreeStream stream_command=new RewriteRuleSubtreeStream(adaptor,"rule command");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:99:5: ( command ( ';' command )* -> ^( COMMANDS ( command )+ ) )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:99:7: command ( ';' command )*
			{
			pushFollow(FOLLOW_command_in_commands437);
			command21=command();
			state._fsp--;

			stream_command.add(command21.getTree());
			// fr\\esir\\tlc\\whilec\\parser\\While.g:99:15: ( ';' command )*
			loop5:
			while (true) {
				int alt5=2;
				int LA5_0 = input.LA(1);
				if ( (LA5_0==34) ) {
					alt5=1;
				}

				switch (alt5) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:99:16: ';' command
					{
					char_literal22=(Token)match(input,34,FOLLOW_34_in_commands440);  
					stream_34.add(char_literal22);

					pushFollow(FOLLOW_command_in_commands442);
					command23=command();
					state._fsp--;

					stream_command.add(command23.getTree());
					}
					break;

				default :
					break loop5;
				}
			}


			// AST REWRITE
			// elements: command
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 99:30: -> ^( COMMANDS ( command )+ )
			{
				// fr\\esir\\tlc\\whilec\\parser\\While.g:99:33: ^( COMMANDS ( command )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(COMMANDS, "COMMANDS"), root_1);
				if ( !(stream_command.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_command.hasNext() ) {
					adaptor.addChild(root_1, stream_command.nextTree());
				}
				stream_command.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "commands"


	public static class command_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "command"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:102:1: command : ( 'nop' -> ^( NOP ) | vars ':=' exprs -> ^( ASSIGN vars exprs ) | 'if' expression 'then' c1= commands ( 'else' c2= commands )? 'fi' -> ^( IF expression $c1 ( $c2)? ) | 'while' expression 'do' commands 'od' -> ^( WHILE expression commands ) | 'for' expression 'do' commands 'od' -> ^( FOR expression commands ) | 'foreach' VARIABLE 'in' expression 'do' commands 'od' -> ^( FOREACH VARIABLE expression commands ) );
	public final WhileParser.command_return command() throws RecognitionException {
		WhileParser.command_return retval = new WhileParser.command_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token string_literal24=null;
		Token string_literal26=null;
		Token string_literal28=null;
		Token string_literal30=null;
		Token string_literal31=null;
		Token string_literal32=null;
		Token string_literal33=null;
		Token string_literal35=null;
		Token string_literal37=null;
		Token string_literal38=null;
		Token string_literal40=null;
		Token string_literal42=null;
		Token string_literal43=null;
		Token VARIABLE44=null;
		Token string_literal45=null;
		Token string_literal47=null;
		Token string_literal49=null;
		ParserRuleReturnScope c1 =null;
		ParserRuleReturnScope c2 =null;
		ParserRuleReturnScope vars25 =null;
		ParserRuleReturnScope exprs27 =null;
		ParserRuleReturnScope expression29 =null;
		ParserRuleReturnScope expression34 =null;
		ParserRuleReturnScope commands36 =null;
		ParserRuleReturnScope expression39 =null;
		ParserRuleReturnScope commands41 =null;
		ParserRuleReturnScope expression46 =null;
		ParserRuleReturnScope commands48 =null;

		CommonTree string_literal24_tree=null;
		CommonTree string_literal26_tree=null;
		CommonTree string_literal28_tree=null;
		CommonTree string_literal30_tree=null;
		CommonTree string_literal31_tree=null;
		CommonTree string_literal32_tree=null;
		CommonTree string_literal33_tree=null;
		CommonTree string_literal35_tree=null;
		CommonTree string_literal37_tree=null;
		CommonTree string_literal38_tree=null;
		CommonTree string_literal40_tree=null;
		CommonTree string_literal42_tree=null;
		CommonTree string_literal43_tree=null;
		CommonTree VARIABLE44_tree=null;
		CommonTree string_literal45_tree=null;
		CommonTree string_literal47_tree=null;
		CommonTree string_literal49_tree=null;
		RewriteRuleTokenStream stream_33=new RewriteRuleTokenStream(adaptor,"token 33");
		RewriteRuleTokenStream stream_44=new RewriteRuleTokenStream(adaptor,"token 44");
		RewriteRuleTokenStream stream_45=new RewriteRuleTokenStream(adaptor,"token 45");
		RewriteRuleTokenStream stream_48=new RewriteRuleTokenStream(adaptor,"token 48");
		RewriteRuleTokenStream stream_37=new RewriteRuleTokenStream(adaptor,"token 37");
		RewriteRuleTokenStream stream_38=new RewriteRuleTokenStream(adaptor,"token 38");
		RewriteRuleTokenStream stream_49=new RewriteRuleTokenStream(adaptor,"token 49");
		RewriteRuleTokenStream stream_39=new RewriteRuleTokenStream(adaptor,"token 39");
		RewriteRuleTokenStream stream_VARIABLE=new RewriteRuleTokenStream(adaptor,"token VARIABLE");
		RewriteRuleTokenStream stream_51=new RewriteRuleTokenStream(adaptor,"token 51");
		RewriteRuleTokenStream stream_40=new RewriteRuleTokenStream(adaptor,"token 40");
		RewriteRuleTokenStream stream_41=new RewriteRuleTokenStream(adaptor,"token 41");
		RewriteRuleTokenStream stream_53=new RewriteRuleTokenStream(adaptor,"token 53");
		RewriteRuleSubtreeStream stream_expression=new RewriteRuleSubtreeStream(adaptor,"rule expression");
		RewriteRuleSubtreeStream stream_exprs=new RewriteRuleSubtreeStream(adaptor,"rule exprs");
		RewriteRuleSubtreeStream stream_vars=new RewriteRuleSubtreeStream(adaptor,"rule vars");
		RewriteRuleSubtreeStream stream_commands=new RewriteRuleSubtreeStream(adaptor,"rule commands");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:103:5: ( 'nop' -> ^( NOP ) | vars ':=' exprs -> ^( ASSIGN vars exprs ) | 'if' expression 'then' c1= commands ( 'else' c2= commands )? 'fi' -> ^( IF expression $c1 ( $c2)? ) | 'while' expression 'do' commands 'od' -> ^( WHILE expression commands ) | 'for' expression 'do' commands 'od' -> ^( FOR expression commands ) | 'foreach' VARIABLE 'in' expression 'do' commands 'od' -> ^( FOREACH VARIABLE expression commands ) )
			int alt7=6;
			switch ( input.LA(1) ) {
			case 48:
				{
				alt7=1;
				}
				break;
			case VARIABLE:
				{
				alt7=2;
				}
				break;
			case 44:
				{
				alt7=3;
				}
				break;
			case 53:
				{
				alt7=4;
				}
				break;
			case 40:
				{
				alt7=5;
				}
				break;
			case 41:
				{
				alt7=6;
				}
				break;
			default:
				NoViableAltException nvae =
					new NoViableAltException("", 7, 0, input);
				throw nvae;
			}
			switch (alt7) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:103:7: 'nop'
					{
					string_literal24=(Token)match(input,48,FOLLOW_48_in_command470);  
					stream_48.add(string_literal24);


					// AST REWRITE
					// elements: 
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 103:13: -> ^( NOP )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:103:16: ^( NOP )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(NOP, "NOP"), root_1);
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 2 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:104:7: vars ':=' exprs
					{
					pushFollow(FOLLOW_vars_in_command484);
					vars25=vars();
					state._fsp--;

					stream_vars.add(vars25.getTree());
					string_literal26=(Token)match(input,33,FOLLOW_33_in_command486);  
					stream_33.add(string_literal26);

					pushFollow(FOLLOW_exprs_in_command488);
					exprs27=exprs();
					state._fsp--;

					stream_exprs.add(exprs27.getTree());

					// AST REWRITE
					// elements: exprs, vars
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 104:23: -> ^( ASSIGN vars exprs )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:104:26: ^( ASSIGN vars exprs )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(ASSIGN, "ASSIGN"), root_1);
						adaptor.addChild(root_1, stream_vars.nextTree());
						adaptor.addChild(root_1, stream_exprs.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 3 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:105:7: 'if' expression 'then' c1= commands ( 'else' c2= commands )? 'fi'
					{
					string_literal28=(Token)match(input,44,FOLLOW_44_in_command506);  
					stream_44.add(string_literal28);

					pushFollow(FOLLOW_expression_in_command508);
					expression29=expression();
					state._fsp--;

					stream_expression.add(expression29.getTree());
					string_literal30=(Token)match(input,51,FOLLOW_51_in_command510);  
					stream_51.add(string_literal30);

					pushFollow(FOLLOW_commands_in_command514);
					c1=commands();
					state._fsp--;

					stream_commands.add(c1.getTree());
					// fr\\esir\\tlc\\whilec\\parser\\While.g:105:42: ( 'else' c2= commands )?
					int alt6=2;
					int LA6_0 = input.LA(1);
					if ( (LA6_0==38) ) {
						alt6=1;
					}
					switch (alt6) {
						case 1 :
							// fr\\esir\\tlc\\whilec\\parser\\While.g:105:43: 'else' c2= commands
							{
							string_literal31=(Token)match(input,38,FOLLOW_38_in_command517);  
							stream_38.add(string_literal31);

							pushFollow(FOLLOW_commands_in_command521);
							c2=commands();
							state._fsp--;

							stream_commands.add(c2.getTree());
							}
							break;

					}

					string_literal32=(Token)match(input,39,FOLLOW_39_in_command525);  
					stream_39.add(string_literal32);


					// AST REWRITE
					// elements: expression, c1, c2
					// token labels: 
					// rule labels: c1, retval, c2
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_c1=new RewriteRuleSubtreeStream(adaptor,"rule c1",c1!=null?c1.getTree():null);
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);
					RewriteRuleSubtreeStream stream_c2=new RewriteRuleSubtreeStream(adaptor,"rule c2",c2!=null?c2.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 106:9: -> ^( IF expression $c1 ( $c2)? )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:106:12: ^( IF expression $c1 ( $c2)? )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(IF, "IF"), root_1);
						adaptor.addChild(root_1, stream_expression.nextTree());
						adaptor.addChild(root_1, stream_c1.nextTree());
						// fr\\esir\\tlc\\whilec\\parser\\While.g:106:33: ( $c2)?
						if ( stream_c2.hasNext() ) {
							adaptor.addChild(root_1, stream_c2.nextTree());
						}
						stream_c2.reset();

						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 4 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:107:7: 'while' expression 'do' commands 'od'
					{
					string_literal33=(Token)match(input,53,FOLLOW_53_in_command556);  
					stream_53.add(string_literal33);

					pushFollow(FOLLOW_expression_in_command558);
					expression34=expression();
					state._fsp--;

					stream_expression.add(expression34.getTree());
					string_literal35=(Token)match(input,37,FOLLOW_37_in_command560);  
					stream_37.add(string_literal35);

					pushFollow(FOLLOW_commands_in_command562);
					commands36=commands();
					state._fsp--;

					stream_commands.add(commands36.getTree());
					string_literal37=(Token)match(input,49,FOLLOW_49_in_command564);  
					stream_49.add(string_literal37);


					// AST REWRITE
					// elements: expression, commands
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 108:9: -> ^( WHILE expression commands )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:108:12: ^( WHILE expression commands )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(WHILE, "WHILE"), root_1);
						adaptor.addChild(root_1, stream_expression.nextTree());
						adaptor.addChild(root_1, stream_commands.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 5 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:109:7: 'for' expression 'do' commands 'od'
					{
					string_literal38=(Token)match(input,40,FOLLOW_40_in_command590);  
					stream_40.add(string_literal38);

					pushFollow(FOLLOW_expression_in_command592);
					expression39=expression();
					state._fsp--;

					stream_expression.add(expression39.getTree());
					string_literal40=(Token)match(input,37,FOLLOW_37_in_command594);  
					stream_37.add(string_literal40);

					pushFollow(FOLLOW_commands_in_command596);
					commands41=commands();
					state._fsp--;

					stream_commands.add(commands41.getTree());
					string_literal42=(Token)match(input,49,FOLLOW_49_in_command598);  
					stream_49.add(string_literal42);


					// AST REWRITE
					// elements: commands, expression
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 110:9: -> ^( FOR expression commands )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:110:12: ^( FOR expression commands )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(FOR, "FOR"), root_1);
						adaptor.addChild(root_1, stream_expression.nextTree());
						adaptor.addChild(root_1, stream_commands.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 6 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:111:7: 'foreach' VARIABLE 'in' expression 'do' commands 'od'
					{
					string_literal43=(Token)match(input,41,FOLLOW_41_in_command624);  
					stream_41.add(string_literal43);

					VARIABLE44=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_command626);  
					stream_VARIABLE.add(VARIABLE44);

					string_literal45=(Token)match(input,45,FOLLOW_45_in_command628);  
					stream_45.add(string_literal45);

					pushFollow(FOLLOW_expression_in_command630);
					expression46=expression();
					state._fsp--;

					stream_expression.add(expression46.getTree());
					string_literal47=(Token)match(input,37,FOLLOW_37_in_command632);  
					stream_37.add(string_literal47);

					pushFollow(FOLLOW_commands_in_command634);
					commands48=commands();
					state._fsp--;

					stream_commands.add(commands48.getTree());
					string_literal49=(Token)match(input,49,FOLLOW_49_in_command636);  
					stream_49.add(string_literal49);


					// AST REWRITE
					// elements: commands, VARIABLE, expression
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 112:9: -> ^( FOREACH VARIABLE expression commands )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:112:12: ^( FOREACH VARIABLE expression commands )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(FOREACH, "FOREACH"), root_1);
						adaptor.addChild(root_1, stream_VARIABLE.nextNode());
						adaptor.addChild(root_1, stream_expression.nextTree());
						adaptor.addChild(root_1, stream_commands.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;

			}
			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "command"


	public static class vars_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "vars"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:115:1: vars : VARIABLE ( ',' VARIABLE )* -> ^( VARS ( VARIABLE )+ ) ;
	public final WhileParser.vars_return vars() throws RecognitionException {
		WhileParser.vars_return retval = new WhileParser.vars_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token VARIABLE50=null;
		Token char_literal51=null;
		Token VARIABLE52=null;

		CommonTree VARIABLE50_tree=null;
		CommonTree char_literal51_tree=null;
		CommonTree VARIABLE52_tree=null;
		RewriteRuleTokenStream stream_VARIABLE=new RewriteRuleTokenStream(adaptor,"token VARIABLE");
		RewriteRuleTokenStream stream_31=new RewriteRuleTokenStream(adaptor,"token 31");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:116:5: ( VARIABLE ( ',' VARIABLE )* -> ^( VARS ( VARIABLE )+ ) )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:116:7: VARIABLE ( ',' VARIABLE )*
			{
			VARIABLE50=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_vars673);  
			stream_VARIABLE.add(VARIABLE50);

			// fr\\esir\\tlc\\whilec\\parser\\While.g:116:16: ( ',' VARIABLE )*
			loop8:
			while (true) {
				int alt8=2;
				int LA8_0 = input.LA(1);
				if ( (LA8_0==31) ) {
					alt8=1;
				}

				switch (alt8) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:116:17: ',' VARIABLE
					{
					char_literal51=(Token)match(input,31,FOLLOW_31_in_vars676);  
					stream_31.add(char_literal51);

					VARIABLE52=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_vars678);  
					stream_VARIABLE.add(VARIABLE52);

					}
					break;

				default :
					break loop8;
				}
			}


			// AST REWRITE
			// elements: VARIABLE
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 116:32: -> ^( VARS ( VARIABLE )+ )
			{
				// fr\\esir\\tlc\\whilec\\parser\\While.g:116:35: ^( VARS ( VARIABLE )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(VARS, "VARS"), root_1);
				if ( !(stream_VARIABLE.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_VARIABLE.hasNext() ) {
					adaptor.addChild(root_1, stream_VARIABLE.nextNode());
				}
				stream_VARIABLE.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "vars"


	public static class exprs_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "exprs"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:119:1: exprs : expression ( ',' expression )* -> ^( EXPRS ( expression )+ ) ;
	public final WhileParser.exprs_return exprs() throws RecognitionException {
		WhileParser.exprs_return retval = new WhileParser.exprs_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token char_literal54=null;
		ParserRuleReturnScope expression53 =null;
		ParserRuleReturnScope expression55 =null;

		CommonTree char_literal54_tree=null;
		RewriteRuleTokenStream stream_31=new RewriteRuleTokenStream(adaptor,"token 31");
		RewriteRuleSubtreeStream stream_expression=new RewriteRuleSubtreeStream(adaptor,"rule expression");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:120:5: ( expression ( ',' expression )* -> ^( EXPRS ( expression )+ ) )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:120:7: expression ( ',' expression )*
			{
			pushFollow(FOLLOW_expression_in_exprs706);
			expression53=expression();
			state._fsp--;

			stream_expression.add(expression53.getTree());
			// fr\\esir\\tlc\\whilec\\parser\\While.g:120:18: ( ',' expression )*
			loop9:
			while (true) {
				int alt9=2;
				int LA9_0 = input.LA(1);
				if ( (LA9_0==31) ) {
					alt9=1;
				}

				switch (alt9) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:120:19: ',' expression
					{
					char_literal54=(Token)match(input,31,FOLLOW_31_in_exprs709);  
					stream_31.add(char_literal54);

					pushFollow(FOLLOW_expression_in_exprs711);
					expression55=expression();
					state._fsp--;

					stream_expression.add(expression55.getTree());
					}
					break;

				default :
					break loop9;
				}
			}


			// AST REWRITE
			// elements: expression
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 120:36: -> ^( EXPRS ( expression )+ )
			{
				// fr\\esir\\tlc\\whilec\\parser\\While.g:120:39: ^( EXPRS ( expression )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(EXPRS, "EXPRS"), root_1);
				if ( !(stream_expression.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_expression.hasNext() ) {
					adaptor.addChild(root_1, stream_expression.nextTree());
				}
				stream_expression.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "exprs"


	public static class expression_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "expression"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:123:1: expression : e1= exprBase ( '=?' e2= exprBase -> ^( EQ $e1 $e2) | -> $e1) ;
	public final WhileParser.expression_return expression() throws RecognitionException {
		WhileParser.expression_return retval = new WhileParser.expression_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token string_literal56=null;
		ParserRuleReturnScope e1 =null;
		ParserRuleReturnScope e2 =null;

		CommonTree string_literal56_tree=null;
		RewriteRuleTokenStream stream_35=new RewriteRuleTokenStream(adaptor,"token 35");
		RewriteRuleSubtreeStream stream_exprBase=new RewriteRuleSubtreeStream(adaptor,"rule exprBase");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:124:5: (e1= exprBase ( '=?' e2= exprBase -> ^( EQ $e1 $e2) | -> $e1) )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:124:7: e1= exprBase ( '=?' e2= exprBase -> ^( EQ $e1 $e2) | -> $e1)
			{
			pushFollow(FOLLOW_exprBase_in_expression741);
			e1=exprBase();
			state._fsp--;

			stream_exprBase.add(e1.getTree());
			// fr\\esir\\tlc\\whilec\\parser\\While.g:124:19: ( '=?' e2= exprBase -> ^( EQ $e1 $e2) | -> $e1)
			int alt10=2;
			int LA10_0 = input.LA(1);
			if ( (LA10_0==35) ) {
				alt10=1;
			}
			else if ( (LA10_0==28||LA10_0==31||LA10_0==34||(LA10_0 >= 37 && LA10_0 <= 39)||LA10_0==49||LA10_0==51) ) {
				alt10=2;
			}

			else {
				NoViableAltException nvae =
					new NoViableAltException("", 10, 0, input);
				throw nvae;
			}

			switch (alt10) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:124:20: '=?' e2= exprBase
					{
					string_literal56=(Token)match(input,35,FOLLOW_35_in_expression744);  
					stream_35.add(string_literal56);

					pushFollow(FOLLOW_exprBase_in_expression748);
					e2=exprBase();
					state._fsp--;

					stream_exprBase.add(e2.getTree());

					// AST REWRITE
					// elements: e1, e2
					// token labels: 
					// rule labels: e1, e2, retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_e1=new RewriteRuleSubtreeStream(adaptor,"rule e1",e1!=null?e1.getTree():null);
					RewriteRuleSubtreeStream stream_e2=new RewriteRuleSubtreeStream(adaptor,"rule e2",e2!=null?e2.getTree():null);
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 124:37: -> ^( EQ $e1 $e2)
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:124:40: ^( EQ $e1 $e2)
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(EQ, "EQ"), root_1);
						adaptor.addChild(root_1, stream_e1.nextTree());
						adaptor.addChild(root_1, stream_e2.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 2 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:124:56: 
					{

					// AST REWRITE
					// elements: e1
					// token labels: 
					// rule labels: e1, retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_e1=new RewriteRuleSubtreeStream(adaptor,"rule e1",e1!=null?e1.getTree():null);
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 124:56: -> $e1
					{
						adaptor.addChild(root_0, stream_e1.nextTree());
					}


					retval.tree = root_0;

					}
					break;

			}

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "expression"


	public static class exprBase_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "exprBase"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:127:1: exprBase : ( 'nil' -> ^( NIL ) | VARIABLE | SYMBOL | '(' 'cons' lexpr ')' -> ^( CONS ( lexpr )? ) | '(' 'list' lexpr ')' -> ^( LIST ( lexpr )? ) | '(' 'hd' exprBase ')' -> ^( HD exprBase ) | '(' 'tl' exprBase ')' -> ^( TL exprBase ) | '(' SYMBOL lexpr ')' -> ^( CALL SYMBOL ( lexpr )? ) );
	public final WhileParser.exprBase_return exprBase() throws RecognitionException {
		WhileParser.exprBase_return retval = new WhileParser.exprBase_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token string_literal57=null;
		Token VARIABLE58=null;
		Token SYMBOL59=null;
		Token char_literal60=null;
		Token string_literal61=null;
		Token char_literal63=null;
		Token char_literal64=null;
		Token string_literal65=null;
		Token char_literal67=null;
		Token char_literal68=null;
		Token string_literal69=null;
		Token char_literal71=null;
		Token char_literal72=null;
		Token string_literal73=null;
		Token char_literal75=null;
		Token char_literal76=null;
		Token SYMBOL77=null;
		Token char_literal79=null;
		ParserRuleReturnScope lexpr62 =null;
		ParserRuleReturnScope lexpr66 =null;
		ParserRuleReturnScope exprBase70 =null;
		ParserRuleReturnScope exprBase74 =null;
		ParserRuleReturnScope lexpr78 =null;

		CommonTree string_literal57_tree=null;
		CommonTree VARIABLE58_tree=null;
		CommonTree SYMBOL59_tree=null;
		CommonTree char_literal60_tree=null;
		CommonTree string_literal61_tree=null;
		CommonTree char_literal63_tree=null;
		CommonTree char_literal64_tree=null;
		CommonTree string_literal65_tree=null;
		CommonTree char_literal67_tree=null;
		CommonTree char_literal68_tree=null;
		CommonTree string_literal69_tree=null;
		CommonTree char_literal71_tree=null;
		CommonTree char_literal72_tree=null;
		CommonTree string_literal73_tree=null;
		CommonTree char_literal75_tree=null;
		CommonTree char_literal76_tree=null;
		CommonTree SYMBOL77_tree=null;
		CommonTree char_literal79_tree=null;
		RewriteRuleTokenStream stream_46=new RewriteRuleTokenStream(adaptor,"token 46");
		RewriteRuleTokenStream stream_47=new RewriteRuleTokenStream(adaptor,"token 47");
		RewriteRuleTokenStream stream_36=new RewriteRuleTokenStream(adaptor,"token 36");
		RewriteRuleTokenStream stream_SYMBOL=new RewriteRuleTokenStream(adaptor,"token SYMBOL");
		RewriteRuleTokenStream stream_29=new RewriteRuleTokenStream(adaptor,"token 29");
		RewriteRuleTokenStream stream_30=new RewriteRuleTokenStream(adaptor,"token 30");
		RewriteRuleTokenStream stream_52=new RewriteRuleTokenStream(adaptor,"token 52");
		RewriteRuleTokenStream stream_43=new RewriteRuleTokenStream(adaptor,"token 43");
		RewriteRuleSubtreeStream stream_lexpr=new RewriteRuleSubtreeStream(adaptor,"rule lexpr");
		RewriteRuleSubtreeStream stream_exprBase=new RewriteRuleSubtreeStream(adaptor,"rule exprBase");

		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:128:5: ( 'nil' -> ^( NIL ) | VARIABLE | SYMBOL | '(' 'cons' lexpr ')' -> ^( CONS ( lexpr )? ) | '(' 'list' lexpr ')' -> ^( LIST ( lexpr )? ) | '(' 'hd' exprBase ')' -> ^( HD exprBase ) | '(' 'tl' exprBase ')' -> ^( TL exprBase ) | '(' SYMBOL lexpr ')' -> ^( CALL SYMBOL ( lexpr )? ) )
			int alt11=8;
			switch ( input.LA(1) ) {
			case 47:
				{
				alt11=1;
				}
				break;
			case VARIABLE:
				{
				alt11=2;
				}
				break;
			case SYMBOL:
				{
				alt11=3;
				}
				break;
			case 29:
				{
				switch ( input.LA(2) ) {
				case 36:
					{
					alt11=4;
					}
					break;
				case 46:
					{
					alt11=5;
					}
					break;
				case 43:
					{
					alt11=6;
					}
					break;
				case 52:
					{
					alt11=7;
					}
					break;
				case SYMBOL:
					{
					alt11=8;
					}
					break;
				default:
					int nvaeMark = input.mark();
					try {
						input.consume();
						NoViableAltException nvae =
							new NoViableAltException("", 11, 4, input);
						throw nvae;
					} finally {
						input.rewind(nvaeMark);
					}
				}
				}
				break;
			default:
				NoViableAltException nvae =
					new NoViableAltException("", 11, 0, input);
				throw nvae;
			}
			switch (alt11) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:128:7: 'nil'
					{
					string_literal57=(Token)match(input,47,FOLLOW_47_in_exprBase785);  
					stream_47.add(string_literal57);


					// AST REWRITE
					// elements: 
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 128:13: -> ^( NIL )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:128:16: ^( NIL )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(NIL, "NIL"), root_1);
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 2 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:129:7: VARIABLE
					{
					root_0 = (CommonTree)adaptor.nil();


					VARIABLE58=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_exprBase799); 
					VARIABLE58_tree = (CommonTree)adaptor.create(VARIABLE58);
					adaptor.addChild(root_0, VARIABLE58_tree);

					}
					break;
				case 3 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:130:7: SYMBOL
					{
					root_0 = (CommonTree)adaptor.nil();


					SYMBOL59=(Token)match(input,SYMBOL,FOLLOW_SYMBOL_in_exprBase807); 
					SYMBOL59_tree = (CommonTree)adaptor.create(SYMBOL59);
					adaptor.addChild(root_0, SYMBOL59_tree);

					}
					break;
				case 4 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:131:7: '(' 'cons' lexpr ')'
					{
					char_literal60=(Token)match(input,29,FOLLOW_29_in_exprBase815);  
					stream_29.add(char_literal60);

					string_literal61=(Token)match(input,36,FOLLOW_36_in_exprBase817);  
					stream_36.add(string_literal61);

					pushFollow(FOLLOW_lexpr_in_exprBase819);
					lexpr62=lexpr();
					state._fsp--;

					stream_lexpr.add(lexpr62.getTree());
					char_literal63=(Token)match(input,30,FOLLOW_30_in_exprBase821);  
					stream_30.add(char_literal63);


					// AST REWRITE
					// elements: lexpr
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 131:28: -> ^( CONS ( lexpr )? )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:131:31: ^( CONS ( lexpr )? )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(CONS, "CONS"), root_1);
						// fr\\esir\\tlc\\whilec\\parser\\While.g:131:38: ( lexpr )?
						if ( stream_lexpr.hasNext() ) {
							adaptor.addChild(root_1, stream_lexpr.nextTree());
						}
						stream_lexpr.reset();

						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 5 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:132:7: '(' 'list' lexpr ')'
					{
					char_literal64=(Token)match(input,29,FOLLOW_29_in_exprBase838);  
					stream_29.add(char_literal64);

					string_literal65=(Token)match(input,46,FOLLOW_46_in_exprBase840);  
					stream_46.add(string_literal65);

					pushFollow(FOLLOW_lexpr_in_exprBase842);
					lexpr66=lexpr();
					state._fsp--;

					stream_lexpr.add(lexpr66.getTree());
					char_literal67=(Token)match(input,30,FOLLOW_30_in_exprBase844);  
					stream_30.add(char_literal67);


					// AST REWRITE
					// elements: lexpr
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 132:28: -> ^( LIST ( lexpr )? )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:132:31: ^( LIST ( lexpr )? )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(LIST, "LIST"), root_1);
						// fr\\esir\\tlc\\whilec\\parser\\While.g:132:38: ( lexpr )?
						if ( stream_lexpr.hasNext() ) {
							adaptor.addChild(root_1, stream_lexpr.nextTree());
						}
						stream_lexpr.reset();

						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 6 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:133:7: '(' 'hd' exprBase ')'
					{
					char_literal68=(Token)match(input,29,FOLLOW_29_in_exprBase861);  
					stream_29.add(char_literal68);

					string_literal69=(Token)match(input,43,FOLLOW_43_in_exprBase863);  
					stream_43.add(string_literal69);

					pushFollow(FOLLOW_exprBase_in_exprBase865);
					exprBase70=exprBase();
					state._fsp--;

					stream_exprBase.add(exprBase70.getTree());
					char_literal71=(Token)match(input,30,FOLLOW_30_in_exprBase867);  
					stream_30.add(char_literal71);


					// AST REWRITE
					// elements: exprBase
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 133:29: -> ^( HD exprBase )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:133:32: ^( HD exprBase )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(HD, "HD"), root_1);
						adaptor.addChild(root_1, stream_exprBase.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 7 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:134:7: '(' 'tl' exprBase ')'
					{
					char_literal72=(Token)match(input,29,FOLLOW_29_in_exprBase883);  
					stream_29.add(char_literal72);

					string_literal73=(Token)match(input,52,FOLLOW_52_in_exprBase885);  
					stream_52.add(string_literal73);

					pushFollow(FOLLOW_exprBase_in_exprBase887);
					exprBase74=exprBase();
					state._fsp--;

					stream_exprBase.add(exprBase74.getTree());
					char_literal75=(Token)match(input,30,FOLLOW_30_in_exprBase889);  
					stream_30.add(char_literal75);


					// AST REWRITE
					// elements: exprBase
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 134:29: -> ^( TL exprBase )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:134:32: ^( TL exprBase )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(TL, "TL"), root_1);
						adaptor.addChild(root_1, stream_exprBase.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 8 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:135:7: '(' SYMBOL lexpr ')'
					{
					char_literal76=(Token)match(input,29,FOLLOW_29_in_exprBase905);  
					stream_29.add(char_literal76);

					SYMBOL77=(Token)match(input,SYMBOL,FOLLOW_SYMBOL_in_exprBase907);  
					stream_SYMBOL.add(SYMBOL77);

					pushFollow(FOLLOW_lexpr_in_exprBase909);
					lexpr78=lexpr();
					state._fsp--;

					stream_lexpr.add(lexpr78.getTree());
					char_literal79=(Token)match(input,30,FOLLOW_30_in_exprBase911);  
					stream_30.add(char_literal79);


					// AST REWRITE
					// elements: SYMBOL, lexpr
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 135:28: -> ^( CALL SYMBOL ( lexpr )? )
					{
						// fr\\esir\\tlc\\whilec\\parser\\While.g:135:31: ^( CALL SYMBOL ( lexpr )? )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(CALL, "CALL"), root_1);
						adaptor.addChild(root_1, stream_SYMBOL.nextNode());
						// fr\\esir\\tlc\\whilec\\parser\\While.g:135:45: ( lexpr )?
						if ( stream_lexpr.hasNext() ) {
							adaptor.addChild(root_1, stream_lexpr.nextTree());
						}
						stream_lexpr.reset();

						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;

			}
			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "exprBase"


	public static class lexpr_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "lexpr"
	// fr\\esir\\tlc\\whilec\\parser\\While.g:138:1: lexpr : ( exprBase )* ;
	public final WhileParser.lexpr_return lexpr() throws RecognitionException {
		WhileParser.lexpr_return retval = new WhileParser.lexpr_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		ParserRuleReturnScope exprBase80 =null;


		try {
			// fr\\esir\\tlc\\whilec\\parser\\While.g:139:5: ( ( exprBase )* )
			// fr\\esir\\tlc\\whilec\\parser\\While.g:139:7: ( exprBase )*
			{
			root_0 = (CommonTree)adaptor.nil();


			// fr\\esir\\tlc\\whilec\\parser\\While.g:139:7: ( exprBase )*
			loop12:
			while (true) {
				int alt12=2;
				int LA12_0 = input.LA(1);
				if ( (LA12_0==SYMBOL||LA12_0==VARIABLE||LA12_0==29||LA12_0==47) ) {
					alt12=1;
				}

				switch (alt12) {
				case 1 :
					// fr\\esir\\tlc\\whilec\\parser\\While.g:139:7: exprBase
					{
					pushFollow(FOLLOW_exprBase_in_lexpr939);
					exprBase80=exprBase();
					state._fsp--;

					adaptor.addChild(root_0, exprBase80.getTree());

					}
					break;

				default :
					break loop12;
				}
			}

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "lexpr"

	// Delegated rules



	public static final BitSet FOLLOW_function_in_program253 = new BitSet(new long[]{0x0000040000000000L});
	public static final BitSet FOLLOW_EOF_in_program256 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_42_in_function282 = new BitSet(new long[]{0x0000000000400000L});
	public static final BitSet FOLLOW_SYMBOL_in_function284 = new BitSet(new long[]{0x0000000100000000L});
	public static final BitSet FOLLOW_32_in_function286 = new BitSet(new long[]{0x0004000000000000L});
	public static final BitSet FOLLOW_definition_in_function288 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_50_in_definition315 = new BitSet(new long[]{0x0000000011000000L});
	public static final BitSet FOLLOW_input_in_definition317 = new BitSet(new long[]{0x0000000010000000L});
	public static final BitSet FOLLOW_28_in_definition319 = new BitSet(new long[]{0x0021130001000000L});
	public static final BitSet FOLLOW_commands_in_definition321 = new BitSet(new long[]{0x0000000010000000L});
	public static final BitSet FOLLOW_28_in_definition323 = new BitSet(new long[]{0x0040000000000000L});
	public static final BitSet FOLLOW_54_in_definition325 = new BitSet(new long[]{0x0000000001000000L});
	public static final BitSet FOLLOW_output_in_definition327 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_inputSub_in_input352 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_VARIABLE_in_inputSub379 = new BitSet(new long[]{0x0000000080000002L});
	public static final BitSet FOLLOW_31_in_inputSub382 = new BitSet(new long[]{0x0000000001000000L});
	public static final BitSet FOLLOW_VARIABLE_in_inputSub385 = new BitSet(new long[]{0x0000000080000002L});
	public static final BitSet FOLLOW_VARIABLE_in_output404 = new BitSet(new long[]{0x0000000080000002L});
	public static final BitSet FOLLOW_31_in_output407 = new BitSet(new long[]{0x0000000001000000L});
	public static final BitSet FOLLOW_VARIABLE_in_output409 = new BitSet(new long[]{0x0000000080000002L});
	public static final BitSet FOLLOW_command_in_commands437 = new BitSet(new long[]{0x0000000400000002L});
	public static final BitSet FOLLOW_34_in_commands440 = new BitSet(new long[]{0x0021130001000000L});
	public static final BitSet FOLLOW_command_in_commands442 = new BitSet(new long[]{0x0000000400000002L});
	public static final BitSet FOLLOW_48_in_command470 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_vars_in_command484 = new BitSet(new long[]{0x0000000200000000L});
	public static final BitSet FOLLOW_33_in_command486 = new BitSet(new long[]{0x0000800021400000L});
	public static final BitSet FOLLOW_exprs_in_command488 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_44_in_command506 = new BitSet(new long[]{0x0000800021400000L});
	public static final BitSet FOLLOW_expression_in_command508 = new BitSet(new long[]{0x0008000000000000L});
	public static final BitSet FOLLOW_51_in_command510 = new BitSet(new long[]{0x0021130001000000L});
	public static final BitSet FOLLOW_commands_in_command514 = new BitSet(new long[]{0x000000C000000000L});
	public static final BitSet FOLLOW_38_in_command517 = new BitSet(new long[]{0x0021130001000000L});
	public static final BitSet FOLLOW_commands_in_command521 = new BitSet(new long[]{0x0000008000000000L});
	public static final BitSet FOLLOW_39_in_command525 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_53_in_command556 = new BitSet(new long[]{0x0000800021400000L});
	public static final BitSet FOLLOW_expression_in_command558 = new BitSet(new long[]{0x0000002000000000L});
	public static final BitSet FOLLOW_37_in_command560 = new BitSet(new long[]{0x0021130001000000L});
	public static final BitSet FOLLOW_commands_in_command562 = new BitSet(new long[]{0x0002000000000000L});
	public static final BitSet FOLLOW_49_in_command564 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_40_in_command590 = new BitSet(new long[]{0x0000800021400000L});
	public static final BitSet FOLLOW_expression_in_command592 = new BitSet(new long[]{0x0000002000000000L});
	public static final BitSet FOLLOW_37_in_command594 = new BitSet(new long[]{0x0021130001000000L});
	public static final BitSet FOLLOW_commands_in_command596 = new BitSet(new long[]{0x0002000000000000L});
	public static final BitSet FOLLOW_49_in_command598 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_41_in_command624 = new BitSet(new long[]{0x0000000001000000L});
	public static final BitSet FOLLOW_VARIABLE_in_command626 = new BitSet(new long[]{0x0000200000000000L});
	public static final BitSet FOLLOW_45_in_command628 = new BitSet(new long[]{0x0000800021400000L});
	public static final BitSet FOLLOW_expression_in_command630 = new BitSet(new long[]{0x0000002000000000L});
	public static final BitSet FOLLOW_37_in_command632 = new BitSet(new long[]{0x0021130001000000L});
	public static final BitSet FOLLOW_commands_in_command634 = new BitSet(new long[]{0x0002000000000000L});
	public static final BitSet FOLLOW_49_in_command636 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_VARIABLE_in_vars673 = new BitSet(new long[]{0x0000000080000002L});
	public static final BitSet FOLLOW_31_in_vars676 = new BitSet(new long[]{0x0000000001000000L});
	public static final BitSet FOLLOW_VARIABLE_in_vars678 = new BitSet(new long[]{0x0000000080000002L});
	public static final BitSet FOLLOW_expression_in_exprs706 = new BitSet(new long[]{0x0000000080000002L});
	public static final BitSet FOLLOW_31_in_exprs709 = new BitSet(new long[]{0x0000800021400000L});
	public static final BitSet FOLLOW_expression_in_exprs711 = new BitSet(new long[]{0x0000000080000002L});
	public static final BitSet FOLLOW_exprBase_in_expression741 = new BitSet(new long[]{0x0000000800000002L});
	public static final BitSet FOLLOW_35_in_expression744 = new BitSet(new long[]{0x0000800021400000L});
	public static final BitSet FOLLOW_exprBase_in_expression748 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_47_in_exprBase785 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_VARIABLE_in_exprBase799 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_SYMBOL_in_exprBase807 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_29_in_exprBase815 = new BitSet(new long[]{0x0000001000000000L});
	public static final BitSet FOLLOW_36_in_exprBase817 = new BitSet(new long[]{0x0000800061400000L});
	public static final BitSet FOLLOW_lexpr_in_exprBase819 = new BitSet(new long[]{0x0000000040000000L});
	public static final BitSet FOLLOW_30_in_exprBase821 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_29_in_exprBase838 = new BitSet(new long[]{0x0000400000000000L});
	public static final BitSet FOLLOW_46_in_exprBase840 = new BitSet(new long[]{0x0000800061400000L});
	public static final BitSet FOLLOW_lexpr_in_exprBase842 = new BitSet(new long[]{0x0000000040000000L});
	public static final BitSet FOLLOW_30_in_exprBase844 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_29_in_exprBase861 = new BitSet(new long[]{0x0000080000000000L});
	public static final BitSet FOLLOW_43_in_exprBase863 = new BitSet(new long[]{0x0000800021400000L});
	public static final BitSet FOLLOW_exprBase_in_exprBase865 = new BitSet(new long[]{0x0000000040000000L});
	public static final BitSet FOLLOW_30_in_exprBase867 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_29_in_exprBase883 = new BitSet(new long[]{0x0010000000000000L});
	public static final BitSet FOLLOW_52_in_exprBase885 = new BitSet(new long[]{0x0000800021400000L});
	public static final BitSet FOLLOW_exprBase_in_exprBase887 = new BitSet(new long[]{0x0000000040000000L});
	public static final BitSet FOLLOW_30_in_exprBase889 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_29_in_exprBase905 = new BitSet(new long[]{0x0000000000400000L});
	public static final BitSet FOLLOW_SYMBOL_in_exprBase907 = new BitSet(new long[]{0x0000800061400000L});
	public static final BitSet FOLLOW_lexpr_in_exprBase909 = new BitSet(new long[]{0x0000000040000000L});
	public static final BitSet FOLLOW_30_in_exprBase911 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_exprBase_in_lexpr939 = new BitSet(new long[]{0x0000800021400002L});
}
