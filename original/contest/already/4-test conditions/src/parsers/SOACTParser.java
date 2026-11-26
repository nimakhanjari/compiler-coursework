// Generated from D:/term6/PLC/contest/prev_term/checked/NameAnalyzer_Ali/NameAnalyzer/src/main/grammar/SOACT.g4 by ANTLR 4.13.2
package parsers;

    import main.ast.nodes.*;
    import main.ast.nodes.declaration.*;
    import main.ast.nodes.expression.*;
    import main.ast.nodes.type.*;
    import main.utils.*;
    import main.ast.nodes.statements.*;
    import main.ast.nodes.expression.value.*;
    import main.ast.nodes.expression.operator.*;
    import java.util.ArrayList;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class SOACTParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		ACTOR=1, INT=2, IF=3, STRING=4, OBSERVERS=5, MSGRCV=6, SELF=7, TRUE=8, 
		ELSE=9, BREAK=10, FOR=11, MSGOBS=12, PUBLIC=13, FALSE=14, BOOLEAN=15, 
		CONTINUE=16, WHILE=17, AUTHORIZED=18, RANGE=19, NULL=20, JOIN=21, PRIVATE=22, 
		TOUPPER=23, TOLOWER=24, LENGTH=25, SET=26, LIST=27, ACTORVAR=28, REMOVE=29, 
		INCLUDE=30, ADD=31, MAIN=32, PRINT=33, REVERSE=34, NEW=35, ID=36, PRIMITIVE=37, 
		IN=38, RECORD=39, PLUS=40, MINUS=41, MULT=42, DIVIDE=43, MOD=44, THROW=45, 
		PIPE_OP=46, EQUAL=47, NOT_EQUAL=48, GREATER_THAN=49, LESS_THAN=50, AND=51, 
		OR=52, NOT=53, INCREMENT=54, DECREMENT=55, QUESTION_MARK=56, ASSIGN=57, 
		LPAR=58, RPAR=59, LBRACK=60, RBRACK=61, LBRACE=62, RBRACE=63, COMMA=64, 
		DOT=65, SEMICOLON=66, COLON=67, INT_VALUE=68, IDENTIFIER=69, STRING_VALUE=70, 
		COMMENT=71, WS=72, GREATER_EQUAL=73, LESS_EQUAL=74;
	public static final int
		RULE_soact = 0, RULE_record = 1, RULE_actorDec = 2, RULE_customPrimitive = 3, 
		RULE_actorVars = 4, RULE_init = 5, RULE_arrayIndex = 6, RULE_type = 7, 
		RULE_container = 8, RULE_constructor = 9, RULE_msgHandler = 10, RULE_arguments = 11, 
		RULE_arrayType = 12, RULE_accesslevels = 13, RULE_authorized = 14, RULE_accesslevelsParam = 15, 
		RULE_forLoop = 16, RULE_forLoopCondition = 17, RULE_range = 18, RULE_whileLoop = 19, 
		RULE_ifBlock = 20, RULE_joinBlock = 21, RULE_joinBlockBody = 22, RULE_pipeStatement = 23, 
		RULE_main = 24, RULE_body = 25, RULE_statements = 26, RULE_initStatement = 27, 
		RULE_throwStatement = 28, RULE_constructorCall = 29, RULE_initRecord = 30, 
		RULE_assignStatement = 31, RULE_exprStatement = 32, RULE_observeStatement = 33, 
		RULE_expressionList = 34, RULE_expression = 35, RULE_primaryExpression = 36, 
		RULE_customPrimAccess = 37, RULE_handlerCall = 38, RULE_primitivesVals = 39;
	private static String[] makeRuleNames() {
		return new String[] {
			"soact", "record", "actorDec", "customPrimitive", "actorVars", "init", 
			"arrayIndex", "type", "container", "constructor", "msgHandler", "arguments", 
			"arrayType", "accesslevels", "authorized", "accesslevelsParam", "forLoop", 
			"forLoopCondition", "range", "whileLoop", "ifBlock", "joinBlock", "joinBlockBody", 
			"pipeStatement", "main", "body", "statements", "initStatement", "throwStatement", 
			"constructorCall", "initRecord", "assignStatement", "exprStatement", 
			"observeStatement", "expressionList", "expression", "primaryExpression", 
			"customPrimAccess", "handlerCall", "primitivesVals"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'Actor'", "'int'", "'if'", "'string'", "'@observers'", "'msgRcv'", 
			"'self'", "'true'", "'else'", "'break'", "'for'", "'msgObs'", "'public'", 
			"'false'", "'boolean'", "'continue'", "'while'", "'@authorized'", "'range'", 
			"'null'", "'join'", "'private'", "'toUpper'", "'toLower'", "'length'", 
			"'Set'", "'List'", "'actorVars'", "'remove'", "'include'", "'add'", "'main'", 
			"'print'", "'reverse'", "'new'", "'ID'", "'primitive'", "'in'", "'Record'", 
			"'+'", "'-'", "'*'", "'/'", "'mod'", "'throw'", "'|>'", "'=='", "'!='", 
			"'>'", "'<'", "'&&'", "'||'", "'!'", "'++'", "'--'", "'?'", "'='", "'('", 
			"')'", "'['", "']'", "'{'", "'}'", "','", "'.'", "';'", "':'", null, 
			null, null, null, null, "'>='", "'<='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "ACTOR", "INT", "IF", "STRING", "OBSERVERS", "MSGRCV", "SELF", 
			"TRUE", "ELSE", "BREAK", "FOR", "MSGOBS", "PUBLIC", "FALSE", "BOOLEAN", 
			"CONTINUE", "WHILE", "AUTHORIZED", "RANGE", "NULL", "JOIN", "PRIVATE", 
			"TOUPPER", "TOLOWER", "LENGTH", "SET", "LIST", "ACTORVAR", "REMOVE", 
			"INCLUDE", "ADD", "MAIN", "PRINT", "REVERSE", "NEW", "ID", "PRIMITIVE", 
			"IN", "RECORD", "PLUS", "MINUS", "MULT", "DIVIDE", "MOD", "THROW", "PIPE_OP", 
			"EQUAL", "NOT_EQUAL", "GREATER_THAN", "LESS_THAN", "AND", "OR", "NOT", 
			"INCREMENT", "DECREMENT", "QUESTION_MARK", "ASSIGN", "LPAR", "RPAR", 
			"LBRACK", "RBRACK", "LBRACE", "RBRACE", "COMMA", "DOT", "SEMICOLON", 
			"COLON", "INT_VALUE", "IDENTIFIER", "STRING_VALUE", "COMMENT", "WS", 
			"GREATER_EQUAL", "LESS_EQUAL"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "SOACT.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public SOACTParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SoactContext extends ParserRuleContext {
		public Soact soactRet;
		public ActorDecContext a;
		public RecordContext r;
		public MainContext m;
		public MainContext main() {
			return getRuleContext(MainContext.class,0);
		}
		public List<ActorDecContext> actorDec() {
			return getRuleContexts(ActorDecContext.class);
		}
		public ActorDecContext actorDec(int i) {
			return getRuleContext(ActorDecContext.class,i);
		}
		public List<RecordContext> record() {
			return getRuleContexts(RecordContext.class);
		}
		public RecordContext record(int i) {
			return getRuleContext(RecordContext.class,i);
		}
		public SoactContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_soact; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterSoact(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitSoact(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitSoact(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SoactContext soact() throws RecognitionException {
		SoactContext _localctx = new SoactContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_soact);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			 ((SoactContext)_localctx).soactRet =  new Soact();
			      _localctx.soactRet.setLine(1);
			setState(89);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ACTOR || _la==RECORD) {
				{
				setState(87);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ACTOR:
					{
					setState(81);
					((SoactContext)_localctx).a = actorDec();
					 _localctx.soactRet.addActorDec(((SoactContext)_localctx).a.actorDecRet); 
					}
					break;
				case RECORD:
					{
					setState(84);
					((SoactContext)_localctx).r = record();
					 _localctx.soactRet.addRecordNode(((SoactContext)_localctx).r.recordNodeRet); 
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(91);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(92);
			((SoactContext)_localctx).m = main();
			 _localctx.soactRet.setMain(((SoactContext)_localctx).m.mainRet); 
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RecordContext extends ParserRuleContext {
		public RecordNode recordNodeRet;
		public Token rec;
		public Token id;
		public InitContext var;
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public TerminalNode RECORD() { return getToken(SOACTParser.RECORD, 0); }
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public List<TerminalNode> SEMICOLON() { return getTokens(SOACTParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(SOACTParser.SEMICOLON, i);
		}
		public List<InitContext> init() {
			return getRuleContexts(InitContext.class);
		}
		public InitContext init(int i) {
			return getRuleContext(InitContext.class,i);
		}
		public RecordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_record; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterRecord(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitRecord(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitRecord(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RecordContext record() throws RecognitionException {
		RecordContext _localctx = new RecordContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_record);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(95);
			((RecordContext)_localctx).rec = match(RECORD);
			setState(96);
			((RecordContext)_localctx).id = match(IDENTIFIER);
			 Identifier identifier = Identifier.createId((((RecordContext)_localctx).id!=null?((RecordContext)_localctx).id.getText():null) ,(((RecordContext)_localctx).id!=null?((RecordContext)_localctx).id.getLine():0));
			    ((RecordContext)_localctx).recordNodeRet =  new RecordNode(identifier, (((RecordContext)_localctx).rec!=null?((RecordContext)_localctx).rec.getLine():0));
			setState(98);
			match(LBRACE);
			setState(103); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(99);
				((RecordContext)_localctx).var = init();
				_localctx.recordNodeRet.addVar(((RecordContext)_localctx).var.varRet);
				setState(101);
				match(SEMICOLON);
				}
				}
				setState(105); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 68920836116L) != 0) || _la==IDENTIFIER );
			setState(107);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActorDecContext extends ParserRuleContext {
		public ActorDec actorDecRet;
		public Token def;
		public Token id;
		public CustomPrimitiveContext c;
		public ActorVarsContext v;
		public ConstructorContext cs;
		public MsgHandlerContext h;
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public TerminalNode ACTOR() { return getToken(SOACTParser.ACTOR, 0); }
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public List<CustomPrimitiveContext> customPrimitive() {
			return getRuleContexts(CustomPrimitiveContext.class);
		}
		public CustomPrimitiveContext customPrimitive(int i) {
			return getRuleContext(CustomPrimitiveContext.class,i);
		}
		public ActorVarsContext actorVars() {
			return getRuleContext(ActorVarsContext.class,0);
		}
		public ConstructorContext constructor() {
			return getRuleContext(ConstructorContext.class,0);
		}
		public List<MsgHandlerContext> msgHandler() {
			return getRuleContexts(MsgHandlerContext.class);
		}
		public MsgHandlerContext msgHandler(int i) {
			return getRuleContext(MsgHandlerContext.class,i);
		}
		public ActorDecContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actorDec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterActorDec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitActorDec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitActorDec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActorDecContext actorDec() throws RecognitionException {
		ActorDecContext _localctx = new ActorDecContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_actorDec);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(109);
			((ActorDecContext)_localctx).def = match(ACTOR);
			setState(110);
			((ActorDecContext)_localctx).id = match(IDENTIFIER);
			 ((ActorDecContext)_localctx).actorDecRet =  new ActorDec(Identifier.createId((((ActorDecContext)_localctx).id!=null?((ActorDecContext)_localctx).id.getText():null) ,(((ActorDecContext)_localctx).id!=null?((ActorDecContext)_localctx).id.getLine():0)), (((ActorDecContext)_localctx).def!=null?((ActorDecContext)_localctx).def.getLine():0)); 
			setState(112);
			match(LBRACE);
			setState(118);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==PRIMITIVE) {
				{
				{
				setState(113);
				((ActorDecContext)_localctx).c = customPrimitive();
				_localctx.actorDecRet.addCustomPrimitive(((ActorDecContext)_localctx).c.cpRet);
				}
				}
				setState(120);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(124);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ACTORVAR) {
				{
				setState(121);
				((ActorDecContext)_localctx).v = actorVars();
				 _localctx.actorDecRet.setActorVars(((ActorDecContext)_localctx).v.argRet.vars);
				                     _localctx.actorDecRet.setAccessExpressions(((ActorDecContext)_localctx).v.argRet.accessLevels); 
				}
			}

			setState(129);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(126);
				((ActorDecContext)_localctx).cs = constructor();
				_localctx.actorDecRet.setConstructor(((ActorDecContext)_localctx).cs.constructorRet);
				}
			}

			setState(136);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==MSGRCV || _la==MSGOBS) {
				{
				{
				setState(131);
				((ActorDecContext)_localctx).h = msgHandler();
				_localctx.actorDecRet.addHandler(((ActorDecContext)_localctx).h.handlerRet);
				}
				}
				setState(138);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(139);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CustomPrimitiveContext extends ParserRuleContext {
		public CustomPrimitiveDeclaration cpRet;
		public Token p;
		public Token id;
		public Token stateId;
		public Token lastStateId;
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public TerminalNode PRIMITIVE() { return getToken(SOACTParser.PRIMITIVE, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(SOACTParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(SOACTParser.IDENTIFIER, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(SOACTParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(SOACTParser.COMMA, i);
		}
		public CustomPrimitiveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_customPrimitive; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterCustomPrimitive(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitCustomPrimitive(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitCustomPrimitive(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CustomPrimitiveContext customPrimitive() throws RecognitionException {
		CustomPrimitiveContext _localctx = new CustomPrimitiveContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_customPrimitive);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(141);
			((CustomPrimitiveContext)_localctx).p = match(PRIMITIVE);
			setState(142);
			((CustomPrimitiveContext)_localctx).id = match(IDENTIFIER);
			((CustomPrimitiveContext)_localctx).cpRet =  new CustomPrimitiveDeclaration(Identifier.createId((((CustomPrimitiveContext)_localctx).id!=null?((CustomPrimitiveContext)_localctx).id.getText():null) ,(((CustomPrimitiveContext)_localctx).id!=null?((CustomPrimitiveContext)_localctx).id.getLine():0)), (((CustomPrimitiveContext)_localctx).p!=null?((CustomPrimitiveContext)_localctx).p.getLine():0));
			setState(144);
			match(LBRACE);
			setState(150);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(145);
					((CustomPrimitiveContext)_localctx).stateId = match(IDENTIFIER);
					_localctx.cpRet.addState(Identifier.createId((((CustomPrimitiveContext)_localctx).stateId!=null?((CustomPrimitiveContext)_localctx).stateId.getText():null) ,(((CustomPrimitiveContext)_localctx).stateId!=null?((CustomPrimitiveContext)_localctx).stateId.getLine():0)));
					setState(147);
					match(COMMA);
					}
					} 
				}
				setState(152);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			}
			setState(153);
			((CustomPrimitiveContext)_localctx).lastStateId = match(IDENTIFIER);
			_localctx.cpRet.addState(Identifier.createId((((CustomPrimitiveContext)_localctx).lastStateId!=null?((CustomPrimitiveContext)_localctx).lastStateId.getText():null) ,(((CustomPrimitiveContext)_localctx).lastStateId!=null?((CustomPrimitiveContext)_localctx).lastStateId.getLine():0)));
			setState(155);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActorVarsContext extends ParserRuleContext {
		public ActorVarsDTO argRet;
		public InitContext var;
		public AccesslevelsContext a;
		public TerminalNode ACTORVAR() { return getToken(SOACTParser.ACTORVAR, 0); }
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public List<TerminalNode> SEMICOLON() { return getTokens(SOACTParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(SOACTParser.SEMICOLON, i);
		}
		public List<InitContext> init() {
			return getRuleContexts(InitContext.class);
		}
		public InitContext init(int i) {
			return getRuleContext(InitContext.class,i);
		}
		public List<TerminalNode> LPAR() { return getTokens(SOACTParser.LPAR); }
		public TerminalNode LPAR(int i) {
			return getToken(SOACTParser.LPAR, i);
		}
		public List<TerminalNode> RPAR() { return getTokens(SOACTParser.RPAR); }
		public TerminalNode RPAR(int i) {
			return getToken(SOACTParser.RPAR, i);
		}
		public List<AccesslevelsContext> accesslevels() {
			return getRuleContexts(AccesslevelsContext.class);
		}
		public AccesslevelsContext accesslevels(int i) {
			return getRuleContext(AccesslevelsContext.class,i);
		}
		public ActorVarsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actorVars; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterActorVars(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitActorVars(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitActorVars(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActorVarsContext actorVars() throws RecognitionException {
		ActorVarsContext _localctx = new ActorVarsContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_actorVars);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ActorVarsContext)_localctx).argRet =  new ActorVarsDTO();
			setState(158);
			match(ACTORVAR);
			setState(159);
			match(LBRACE);
			setState(173);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68920836116L) != 0) || _la==IDENTIFIER) {
				{
				{
				setState(160);
				((ActorVarsContext)_localctx).var = init();
				 _localctx.argRet.vars.add(((ActorVarsContext)_localctx).var.varRet); 
				setState(167);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LPAR) {
					{
					setState(162);
					match(LPAR);
					setState(163);
					((ActorVarsContext)_localctx).a = accesslevels();
					 _localctx.argRet.accessLevels.add(new ArrayList<>(((ActorVarsContext)_localctx).a.accessLevelsRet)); 
					setState(165);
					match(RPAR);
					}
				}

				setState(169);
				match(SEMICOLON);
				}
				}
				setState(175);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(176);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InitContext extends ParserRuleContext {
		public VarDeclaration varRet;
		public TypeContext t1;
		public Token id;
		public ArrayIndexContext a;
		public ArrayTypeContext t2;
		public ContainerContext t3;
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public ArrayIndexContext arrayIndex() {
			return getRuleContext(ArrayIndexContext.class,0);
		}
		public ArrayTypeContext arrayType() {
			return getRuleContext(ArrayTypeContext.class,0);
		}
		public ContainerContext container() {
			return getRuleContext(ContainerContext.class,0);
		}
		public InitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_init; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterInit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitInit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitInit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitContext init() throws RecognitionException {
		InitContext _localctx = new InitContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_init);
		int _la;
		try {
			setState(194);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(178);
				((InitContext)_localctx).t1 = type();
				setState(179);
				((InitContext)_localctx).id = match(IDENTIFIER);
				((InitContext)_localctx).varRet =  new VarDeclaration(Identifier.createId((((InitContext)_localctx).id!=null?((InitContext)_localctx).id.getText():null) ,(((InitContext)_localctx).id!=null?((InitContext)_localctx).id.getLine():0)), (((InitContext)_localctx).id!=null?((InitContext)_localctx).id.getLine():0), ((InitContext)_localctx).t1.typeRet);
				setState(184);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LBRACK) {
					{
					setState(181);
					((InitContext)_localctx).a = arrayIndex();
					 _localctx.varRet.setArrayIndex(((InitContext)_localctx).a.arrayIndexRet); 
					}
				}

				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				{
				setState(186);
				((InitContext)_localctx).t2 = arrayType();
				setState(187);
				((InitContext)_localctx).id = match(IDENTIFIER);
				((InitContext)_localctx).varRet =  new VarDeclaration(Identifier.createId((((InitContext)_localctx).id!=null?((InitContext)_localctx).id.getText():null) ,(((InitContext)_localctx).id!=null?((InitContext)_localctx).id.getLine():0)), (((InitContext)_localctx).id!=null?((InitContext)_localctx).id.getLine():0), ((InitContext)_localctx).t2.arrayTypeRet);
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				{
				setState(190);
				((InitContext)_localctx).t3 = container();
				setState(191);
				((InitContext)_localctx).id = match(IDENTIFIER);
				((InitContext)_localctx).varRet =  new VarDeclaration(Identifier.createId((((InitContext)_localctx).id!=null?((InitContext)_localctx).id.getText():null) ,(((InitContext)_localctx).id!=null?((InitContext)_localctx).id.getLine():0)), (((InitContext)_localctx).id!=null?((InitContext)_localctx).id.getLine():0), ((InitContext)_localctx).t3.containerRet);
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayIndexContext extends ParserRuleContext {
		public ArrayIndex arrayIndexRet;
		public Token i;
		public TerminalNode LBRACK() { return getToken(SOACTParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(SOACTParser.RBRACK, 0); }
		public TerminalNode INT_VALUE() { return getToken(SOACTParser.INT_VALUE, 0); }
		public ArrayIndexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayIndex; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterArrayIndex(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitArrayIndex(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitArrayIndex(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayIndexContext arrayIndex() throws RecognitionException {
		ArrayIndexContext _localctx = new ArrayIndexContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_arrayIndex);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(196);
			match(LBRACK);
			setState(197);
			((ArrayIndexContext)_localctx).i = match(INT_VALUE);
			 ((ArrayIndexContext)_localctx).arrayIndexRet =  new ArrayIndex((((ArrayIndexContext)_localctx).i!=null?((ArrayIndexContext)_localctx).i.getText():null)); 
			setState(199);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public Type typeRet;
		public Token i1;
		public Token s;
		public Token b;
		public Token i2;
		public Token i3;
		public TerminalNode INT() { return getToken(SOACTParser.INT, 0); }
		public TerminalNode STRING() { return getToken(SOACTParser.STRING, 0); }
		public TerminalNode BOOLEAN() { return getToken(SOACTParser.BOOLEAN, 0); }
		public TerminalNode ID() { return getToken(SOACTParser.ID, 0); }
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_type);
		try {
			setState(211);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				enterOuterAlt(_localctx, 1);
				{
				setState(201);
				((TypeContext)_localctx).i1 = match(INT);
				 ((TypeContext)_localctx).typeRet =  new IntType(); _localctx.typeRet.setLine((((TypeContext)_localctx).i1!=null?((TypeContext)_localctx).i1.getLine():0)); 
				}
				break;
			case STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(203);
				((TypeContext)_localctx).s = match(STRING);
				 ((TypeContext)_localctx).typeRet =  new StringType(); _localctx.typeRet.setLine((((TypeContext)_localctx).s!=null?((TypeContext)_localctx).s.getLine():0)); 
				}
				break;
			case BOOLEAN:
				enterOuterAlt(_localctx, 3);
				{
				setState(205);
				((TypeContext)_localctx).b = match(BOOLEAN);
				 ((TypeContext)_localctx).typeRet =  new BooleanType(); _localctx.typeRet.setLine((((TypeContext)_localctx).b!=null?((TypeContext)_localctx).b.getLine():0)); 
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 4);
				{
				setState(207);
				((TypeContext)_localctx).i2 = match(ID);
				 ((TypeContext)_localctx).typeRet =  new IdType(); _localctx.typeRet.setLine((((TypeContext)_localctx).i2!=null?((TypeContext)_localctx).i2.getLine():0)); 
				}
				break;
			case IDENTIFIER:
				enterOuterAlt(_localctx, 5);
				{
				setState(209);
				((TypeContext)_localctx).i3 = match(IDENTIFIER);
				 ((TypeContext)_localctx).typeRet =  new OtherType((((TypeContext)_localctx).i3!=null?((TypeContext)_localctx).i3.getText():null)); _localctx.typeRet.setLine((((TypeContext)_localctx).i3!=null?((TypeContext)_localctx).i3.getLine():0)); 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ContainerContext extends ParserRuleContext {
		public Type containerRet;
		public Token s;
		public Token l;
		public TypeContext t;
		public TerminalNode LESS_THAN() { return getToken(SOACTParser.LESS_THAN, 0); }
		public TerminalNode GREATER_THAN() { return getToken(SOACTParser.GREATER_THAN, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode SET() { return getToken(SOACTParser.SET, 0); }
		public TerminalNode LIST() { return getToken(SOACTParser.LIST, 0); }
		public ContainerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_container; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterContainer(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitContainer(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitContainer(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ContainerContext container() throws RecognitionException {
		ContainerContext _localctx = new ContainerContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_container);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(215);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SET:
				{
				setState(213);
				((ContainerContext)_localctx).s = match(SET);
				}
				break;
			case LIST:
				{
				setState(214);
				((ContainerContext)_localctx).l = match(LIST);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(217);
			match(LESS_THAN);
			setState(218);
			((ContainerContext)_localctx).t = type();

			        if ((((ContainerContext)_localctx).l!=null?((ContainerContext)_localctx).l.getText():null) == null)
			            ((ContainerContext)_localctx).containerRet =  new SetType(((ContainerContext)_localctx).t.typeRet);
			        else
			            ((ContainerContext)_localctx).containerRet =  new ListType(((ContainerContext)_localctx).t.typeRet);
			    
			setState(220);
			match(GREATER_THAN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorContext extends ParserRuleContext {
		public ConstructorDto constructorRet;
		public Token id;
		public ArgumentsContext args;
		public BodyContext b;
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public ConstructorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterConstructor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitConstructor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitConstructor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstructorContext constructor() throws RecognitionException {
		ConstructorContext _localctx = new ConstructorContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_constructor);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ConstructorContext)_localctx).constructorRet =  new ConstructorDto();
			setState(223);
			((ConstructorContext)_localctx).id = match(IDENTIFIER);
			_localctx.constructorRet.name = (((ConstructorContext)_localctx).id!=null?((ConstructorContext)_localctx).id.getText():null);
			setState(225);
			match(LPAR);
			setState(229);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68920836116L) != 0) || _la==IDENTIFIER) {
				{
				setState(226);
				((ConstructorContext)_localctx).args = arguments();
				_localctx.constructorRet.args.addAll(((ConstructorContext)_localctx).args.argsRet);
				}
			}

			setState(231);
			match(RPAR);
			setState(232);
			match(LBRACE);
			setState(233);
			((ConstructorContext)_localctx).b = body();
			_localctx.constructorRet.body.addAll(((ConstructorContext)_localctx).b.bodyRet);
			setState(235);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MsgHandlerContext extends ParserRuleContext {
		public Handler handlerRet;
		public Token srv;
		public Token obs;
		public AuthorizedContext a;
		public Token id_name;
		public ArgumentsContext args;
		public BodyContext b;
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public TerminalNode MSGRCV() { return getToken(SOACTParser.MSGRCV, 0); }
		public TerminalNode MSGOBS() { return getToken(SOACTParser.MSGOBS, 0); }
		public AuthorizedContext authorized() {
			return getRuleContext(AuthorizedContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public MsgHandlerContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_msgHandler; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterMsgHandler(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitMsgHandler(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitMsgHandler(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MsgHandlerContext msgHandler() throws RecognitionException {
		MsgHandlerContext _localctx = new MsgHandlerContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_msgHandler);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			String type ;
			setState(242);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MSGRCV:
				{
				setState(238);
				((MsgHandlerContext)_localctx).srv = match(MSGRCV);
				type = (((MsgHandlerContext)_localctx).srv!=null?((MsgHandlerContext)_localctx).srv.getText():null);
				                   ((MsgHandlerContext)_localctx).handlerRet =  new ServiceHandler((((MsgHandlerContext)_localctx).srv!=null?((MsgHandlerContext)_localctx).srv.getLine():0));
				}
				break;
			case MSGOBS:
				{
				setState(240);
				((MsgHandlerContext)_localctx).obs = match(MSGOBS);
				type = (((MsgHandlerContext)_localctx).obs!=null?((MsgHandlerContext)_localctx).obs.getText():null);
				                  ((MsgHandlerContext)_localctx).handlerRet =  new ObserveHandler((((MsgHandlerContext)_localctx).obs!=null?((MsgHandlerContext)_localctx).obs.getLine():0));
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(247);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AUTHORIZED) {
				{
				setState(244);
				((MsgHandlerContext)_localctx).a = authorized();
				_localctx.handlerRet.setAuthorizationExpressions(((MsgHandlerContext)_localctx).a.authorizeRet); 
				}
			}

			setState(249);
			((MsgHandlerContext)_localctx).id_name = match(IDENTIFIER);
			_localctx.handlerRet.setName(Identifier.createId((((MsgHandlerContext)_localctx).id_name!=null?((MsgHandlerContext)_localctx).id_name.getText():null) ,(((MsgHandlerContext)_localctx).id_name!=null?((MsgHandlerContext)_localctx).id_name.getLine():0)));
			setState(251);
			match(LPAR);
			setState(255);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68920836116L) != 0) || _la==IDENTIFIER) {
				{
				setState(252);
				((MsgHandlerContext)_localctx).args = arguments();
				_localctx.handlerRet.setArgs(((MsgHandlerContext)_localctx).args.argsRet);
				}
			}

			setState(257);
			match(RPAR);
			setState(258);
			match(LBRACE);
			setState(259);
			((MsgHandlerContext)_localctx).b = body();
			_localctx.handlerRet.setBody(((MsgHandlerContext)_localctx).b.bodyRet);
			setState(261);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsContext extends ParserRuleContext {
		public ArrayList<VarDeclaration> argsRet;
		public InitContext arg;
		public InitContext otherArg;
		public List<InitContext> init() {
			return getRuleContexts(InitContext.class);
		}
		public InitContext init(int i) {
			return getRuleContext(InitContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(SOACTParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(SOACTParser.COMMA, i);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterArguments(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitArguments(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitArguments(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_arguments);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ArgumentsContext)_localctx).argsRet =  new ArrayList<>();
			setState(264);
			((ArgumentsContext)_localctx).arg = init();
			_localctx.argsRet.add(((ArgumentsContext)_localctx).arg.varRet);
			setState(272);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(266);
				match(COMMA);
				setState(267);
				((ArgumentsContext)_localctx).otherArg = init();
				_localctx.argsRet.add(((ArgumentsContext)_localctx).otherArg.varRet);
				}
				}
				setState(274);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayTypeContext extends ParserRuleContext {
		public Type arrayTypeRet;
		public TypeContext t;
		public TerminalNode LBRACK() { return getToken(SOACTParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(SOACTParser.RBRACK, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ArrayTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterArrayType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitArrayType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitArrayType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayTypeContext arrayType() throws RecognitionException {
		ArrayTypeContext _localctx = new ArrayTypeContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_arrayType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(275);
			((ArrayTypeContext)_localctx).t = type();
			 ((ArrayTypeContext)_localctx).arrayTypeRet =  new ArrayType(((ArrayTypeContext)_localctx).t.typeRet); 
			setState(277);
			match(LBRACK);
			setState(278);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccesslevelsContext extends ParserRuleContext {
		public ArrayList<Expression> accessLevelsRet;
		public AccesslevelsParamContext p;
		public AccesslevelsParamContext lp;
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode COMMA() { return getToken(SOACTParser.COMMA, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public List<AccesslevelsParamContext> accesslevelsParam() {
			return getRuleContexts(AccesslevelsParamContext.class);
		}
		public AccesslevelsParamContext accesslevelsParam(int i) {
			return getRuleContext(AccesslevelsParamContext.class,i);
		}
		public TerminalNode PUBLIC() { return getToken(SOACTParser.PUBLIC, 0); }
		public TerminalNode PRIVATE() { return getToken(SOACTParser.PRIVATE, 0); }
		public AccesslevelsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_accesslevels; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterAccesslevels(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitAccesslevels(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitAccesslevels(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AccesslevelsContext accesslevels() throws RecognitionException {
		AccesslevelsContext _localctx = new AccesslevelsContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_accesslevels);
		try {
			enterOuterAlt(_localctx, 1);
			{
			((AccesslevelsContext)_localctx).accessLevelsRet =  new ArrayList<>();
			setState(283);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PUBLIC:
				{
				{
				setState(281);
				match(PUBLIC);
				}
				}
				break;
			case PRIVATE:
				{
				{
				setState(282);
				match(PRIVATE);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(285);
			match(LPAR);
			setState(286);
			((AccesslevelsContext)_localctx).p = accesslevelsParam();
			_localctx.accessLevelsRet.addAll(((AccesslevelsContext)_localctx).p.accessLevelsParamRet);
			setState(288);
			match(COMMA);
			setState(289);
			((AccesslevelsContext)_localctx).lp = accesslevelsParam();
			_localctx.accessLevelsRet.addAll(((AccesslevelsContext)_localctx).lp.accessLevelsParamRet);
			setState(291);
			match(RPAR);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AuthorizedContext extends ParserRuleContext {
		public ArrayList<Expression> authorizeRet;
		public AccesslevelsContext a;
		public TerminalNode AUTHORIZED() { return getToken(SOACTParser.AUTHORIZED, 0); }
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public AccesslevelsContext accesslevels() {
			return getRuleContext(AccesslevelsContext.class,0);
		}
		public AuthorizedContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_authorized; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterAuthorized(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitAuthorized(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitAuthorized(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AuthorizedContext authorized() throws RecognitionException {
		AuthorizedContext _localctx = new AuthorizedContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_authorized);
		try {
			enterOuterAlt(_localctx, 1);
			{
			((AuthorizedContext)_localctx).authorizeRet =  new ArrayList<>();
			setState(294);
			match(AUTHORIZED);
			setState(295);
			match(LPAR);
			setState(296);
			((AuthorizedContext)_localctx).a = accesslevels();
			_localctx.authorizeRet.addAll(((AuthorizedContext)_localctx).a.accessLevelsRet);
			setState(298);
			match(RPAR);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccesslevelsParamContext extends ParserRuleContext {
		public ArrayList<Expression> accessLevelsParamRet;
		public Token id;
		public AccesslevelsContext a;
		public TerminalNode NULL() { return getToken(SOACTParser.NULL, 0); }
		public TerminalNode SELF() { return getToken(SOACTParser.SELF, 0); }
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public AccesslevelsContext accesslevels() {
			return getRuleContext(AccesslevelsContext.class,0);
		}
		public AccesslevelsParamContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_accesslevelsParam; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterAccesslevelsParam(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitAccesslevelsParam(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitAccesslevelsParam(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AccesslevelsParamContext accesslevelsParam() throws RecognitionException {
		AccesslevelsParamContext _localctx = new AccesslevelsParamContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_accesslevelsParam);
		try {
			enterOuterAlt(_localctx, 1);
			{
			((AccesslevelsParamContext)_localctx).accessLevelsParamRet =  new ArrayList<>();
			setState(308);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(301);
				((AccesslevelsParamContext)_localctx).id = match(IDENTIFIER);
				_localctx.accessLevelsParamRet.add(Identifier.createId((((AccesslevelsParamContext)_localctx).id!=null?((AccesslevelsParamContext)_localctx).id.getText():null), (((AccesslevelsParamContext)_localctx).id!=null?((AccesslevelsParamContext)_localctx).id.getLine():0)));
				}
				break;
			case NULL:
				{
				setState(303);
				match(NULL);
				}
				break;
			case SELF:
				{
				setState(304);
				match(SELF);
				}
				break;
			case PUBLIC:
			case PRIVATE:
				{
				setState(305);
				((AccesslevelsParamContext)_localctx).a = accesslevels();
				_localctx.accessLevelsParamRet.addAll(((AccesslevelsParamContext)_localctx).a.accessLevelsRet);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForLoopContext extends ParserRuleContext {
		public ForStatement forRet;
		public Token def;
		public ForLoopConditionContext c;
		public BodyContext b;
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public TerminalNode FOR() { return getToken(SOACTParser.FOR, 0); }
		public ForLoopConditionContext forLoopCondition() {
			return getRuleContext(ForLoopConditionContext.class,0);
		}
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public ForLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forLoop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterForLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitForLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitForLoop(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForLoopContext forLoop() throws RecognitionException {
		ForLoopContext _localctx = new ForLoopContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_forLoop);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(310);
			((ForLoopContext)_localctx).def = match(FOR);
			setState(311);
			((ForLoopContext)_localctx).c = forLoopCondition();
			setState(312);
			match(LBRACE);
			setState(313);
			((ForLoopContext)_localctx).b = body();
			((ForLoopContext)_localctx).forRet =  new ForStatement(((ForLoopContext)_localctx).c.condRet, ((ForLoopContext)_localctx).b.bodyRet, (((ForLoopContext)_localctx).def!=null?((ForLoopContext)_localctx).def.getLine():0));
			setState(315);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForLoopConditionContext extends ParserRuleContext {
		public ArrayList<Expression> condRet;
		public Token id;
		public Token rangeId;
		public RangeContext r;
		public RangeContext range;
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode IN() { return getToken(SOACTParser.IN, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(SOACTParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(SOACTParser.IDENTIFIER, i);
		}
		public RangeContext range() {
			return getRuleContext(RangeContext.class,0);
		}
		public ForLoopConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forLoopCondition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterForLoopCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitForLoopCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitForLoopCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForLoopConditionContext forLoopCondition() throws RecognitionException {
		ForLoopConditionContext _localctx = new ForLoopConditionContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_forLoopCondition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			((ForLoopConditionContext)_localctx).condRet =  new ArrayList<>();
			setState(318);
			match(LPAR);
			setState(319);
			((ForLoopConditionContext)_localctx).id = match(IDENTIFIER);
			_localctx.condRet.add(Identifier.createId((((ForLoopConditionContext)_localctx).id!=null?((ForLoopConditionContext)_localctx).id.getText():null), (((ForLoopConditionContext)_localctx).id!=null?((ForLoopConditionContext)_localctx).id.getLine():0)));
			setState(321);
			match(IN);
			setState(327);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(322);
				((ForLoopConditionContext)_localctx).rangeId = match(IDENTIFIER);
				_localctx.condRet.add(Identifier.createId((((ForLoopConditionContext)_localctx).rangeId!=null?((ForLoopConditionContext)_localctx).rangeId.getText():null), (((ForLoopConditionContext)_localctx).rangeId!=null?((ForLoopConditionContext)_localctx).rangeId.getLine():0)));
				}
				break;
			case RANGE:
				{
				setState(324);
				((ForLoopConditionContext)_localctx).r = ((ForLoopConditionContext)_localctx).range = range();
				_localctx.condRet.addAll(((ForLoopConditionContext)_localctx).range.rangeRet);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(329);
			match(RPAR);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RangeContext extends ParserRuleContext {
		public ArrayList<Expression> rangeRet;
		public Token id1;
		public Token i1;
		public Token id2;
		public Token i2;
		public TerminalNode RANGE() { return getToken(SOACTParser.RANGE, 0); }
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode COMMA() { return getToken(SOACTParser.COMMA, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(SOACTParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(SOACTParser.IDENTIFIER, i);
		}
		public List<TerminalNode> INT_VALUE() { return getTokens(SOACTParser.INT_VALUE); }
		public TerminalNode INT_VALUE(int i) {
			return getToken(SOACTParser.INT_VALUE, i);
		}
		public RangeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_range; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterRange(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitRange(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitRange(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RangeContext range() throws RecognitionException {
		RangeContext _localctx = new RangeContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_range);
		try {
			enterOuterAlt(_localctx, 1);
			{
			((RangeContext)_localctx).rangeRet =  new ArrayList<>();
			setState(332);
			match(RANGE);
			setState(333);
			match(LPAR);
			setState(338);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(334);
				((RangeContext)_localctx).id1 = match(IDENTIFIER);
				_localctx.rangeRet.add(Identifier.createId((((RangeContext)_localctx).id1!=null?((RangeContext)_localctx).id1.getText():null), (((RangeContext)_localctx).id1!=null?((RangeContext)_localctx).id1.getLine():0)));
				}
				break;
			case INT_VALUE:
				{
				setState(336);
				((RangeContext)_localctx).i1 = match(INT_VALUE);
				_localctx.rangeRet.add(new IntValue((((RangeContext)_localctx).i1!=null?Integer.valueOf(((RangeContext)_localctx).i1.getText()):0)));
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(340);
			match(COMMA);
			setState(345);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(341);
				((RangeContext)_localctx).id2 = match(IDENTIFIER);
				_localctx.rangeRet.add(Identifier.createId((((RangeContext)_localctx).id2!=null?((RangeContext)_localctx).id2.getText():null), (((RangeContext)_localctx).id2!=null?((RangeContext)_localctx).id2.getLine():0)));
				}
				break;
			case INT_VALUE:
				{
				setState(343);
				((RangeContext)_localctx).i2 = match(INT_VALUE);
				_localctx.rangeRet.add(new IntValue((((RangeContext)_localctx).i2!=null?Integer.valueOf(((RangeContext)_localctx).i2.getText()):0)));
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(347);
			match(RPAR);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileLoopContext extends ParserRuleContext {
		public WhileStatement whileRet;
		public Token def;
		public ExpressionContext ex;
		public BodyContext b;
		public BodyContext body;
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public TerminalNode WHILE() { return getToken(SOACTParser.WHILE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public WhileLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileLoop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterWhileLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitWhileLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitWhileLoop(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileLoopContext whileLoop() throws RecognitionException {
		WhileLoopContext _localctx = new WhileLoopContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_whileLoop);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(349);
			((WhileLoopContext)_localctx).def = match(WHILE);
			setState(350);
			match(LPAR);
			setState(351);
			((WhileLoopContext)_localctx).ex = expression(0);
			setState(352);
			match(RPAR);
			setState(353);
			match(LBRACE);
			setState(354);
			((WhileLoopContext)_localctx).b = ((WhileLoopContext)_localctx).body = body();
			((WhileLoopContext)_localctx).whileRet =  new WhileStatement(((WhileLoopContext)_localctx).ex.expRet, ((WhileLoopContext)_localctx).body.bodyRet, (((WhileLoopContext)_localctx).def!=null?((WhileLoopContext)_localctx).def.getLine():0));
			setState(356);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfBlockContext extends ParserRuleContext {
		public IfStatement ifRet;
		public Token def;
		public ExpressionContext ifExp;
		public BodyContext ifBody;
		public Token elif;
		public ExpressionContext elseIfExp;
		public BodyContext elseIfBody;
		public BodyContext elseBody;
		public List<TerminalNode> LPAR() { return getTokens(SOACTParser.LPAR); }
		public TerminalNode LPAR(int i) {
			return getToken(SOACTParser.LPAR, i);
		}
		public List<TerminalNode> RPAR() { return getTokens(SOACTParser.RPAR); }
		public TerminalNode RPAR(int i) {
			return getToken(SOACTParser.RPAR, i);
		}
		public List<TerminalNode> LBRACE() { return getTokens(SOACTParser.LBRACE); }
		public TerminalNode LBRACE(int i) {
			return getToken(SOACTParser.LBRACE, i);
		}
		public List<TerminalNode> RBRACE() { return getTokens(SOACTParser.RBRACE); }
		public TerminalNode RBRACE(int i) {
			return getToken(SOACTParser.RBRACE, i);
		}
		public List<TerminalNode> IF() { return getTokens(SOACTParser.IF); }
		public TerminalNode IF(int i) {
			return getToken(SOACTParser.IF, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<BodyContext> body() {
			return getRuleContexts(BodyContext.class);
		}
		public BodyContext body(int i) {
			return getRuleContext(BodyContext.class,i);
		}
		public List<TerminalNode> ELSE() { return getTokens(SOACTParser.ELSE); }
		public TerminalNode ELSE(int i) {
			return getToken(SOACTParser.ELSE, i);
		}
		public IfBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterIfBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitIfBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitIfBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfBlockContext ifBlock() throws RecognitionException {
		IfBlockContext _localctx = new IfBlockContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_ifBlock);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(358);
			((IfBlockContext)_localctx).def = match(IF);
			((IfBlockContext)_localctx).ifRet =  new IfStatement((((IfBlockContext)_localctx).def!=null?((IfBlockContext)_localctx).def.getLine():0));
			setState(360);
			match(LPAR);
			setState(361);
			((IfBlockContext)_localctx).ifExp = expression(0);
			_localctx.ifRet.setIfConds(((IfBlockContext)_localctx).ifExp.expRet);
			setState(363);
			match(RPAR);
			setState(364);
			match(LBRACE);
			setState(365);
			((IfBlockContext)_localctx).ifBody = body();
			_localctx.ifRet.setIfBody(((IfBlockContext)_localctx).ifBody.bodyRet);
			setState(367);
			match(RBRACE);
			setState(381);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(368);
					((IfBlockContext)_localctx).elif = match(ELSE);
					setState(369);
					match(IF);
					setState(370);
					match(LPAR);
					setState(371);
					((IfBlockContext)_localctx).elseIfExp = expression(0);
					_localctx.ifRet.addElseIfcond(((IfBlockContext)_localctx).elseIfExp.expRet);
					setState(373);
					match(RPAR);
					setState(374);
					match(LBRACE);
					setState(375);
					((IfBlockContext)_localctx).elseIfBody = body();
					_localctx.ifRet.addElseIfBody(((IfBlockContext)_localctx).elseIfBody.bodyRet);
					setState(377);
					match(RBRACE);
					}
					} 
				}
				setState(383);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			}
			setState(390);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(384);
				match(ELSE);
				setState(385);
				match(LBRACE);
				setState(386);
				((IfBlockContext)_localctx).elseBody = body();
				_localctx.ifRet.setElseBody(((IfBlockContext)_localctx).elseBody.bodyRet);
				setState(388);
				match(RBRACE);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JoinBlockContext extends ParserRuleContext {
		public JoinStatement joinRet;
		public Token def;
		public JoinBlockBodyContext jb;
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public TerminalNode JOIN() { return getToken(SOACTParser.JOIN, 0); }
		public JoinBlockBodyContext joinBlockBody() {
			return getRuleContext(JoinBlockBodyContext.class,0);
		}
		public JoinBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_joinBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterJoinBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitJoinBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitJoinBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JoinBlockContext joinBlock() throws RecognitionException {
		JoinBlockContext _localctx = new JoinBlockContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_joinBlock);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(392);
			((JoinBlockContext)_localctx).def = match(JOIN);
			((JoinBlockContext)_localctx).joinRet =  new JoinStatement((((JoinBlockContext)_localctx).def!=null?((JoinBlockContext)_localctx).def.getLine():0));
			setState(394);
			match(LBRACE);
			setState(395);
			((JoinBlockContext)_localctx).jb = joinBlockBody();
			_localctx.joinRet.setBody(((JoinBlockContext)_localctx).jb.joinBodyRet);
			setState(397);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JoinBlockBodyContext extends ParserRuleContext {
		public ArrayList<Statement> joinBodyRet;
		public BodyContext b1;
		public PipeStatementContext p;
		public BodyContext b2;
		public List<BodyContext> body() {
			return getRuleContexts(BodyContext.class);
		}
		public BodyContext body(int i) {
			return getRuleContext(BodyContext.class,i);
		}
		public PipeStatementContext pipeStatement() {
			return getRuleContext(PipeStatementContext.class,0);
		}
		public JoinBlockBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_joinBlockBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterJoinBlockBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitJoinBlockBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitJoinBlockBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JoinBlockBodyContext joinBlockBody() throws RecognitionException {
		JoinBlockBodyContext _localctx = new JoinBlockBodyContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_joinBlockBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((JoinBlockBodyContext)_localctx).joinBodyRet =  new ArrayList<>();
			setState(400);
			((JoinBlockBodyContext)_localctx).b1 = body();
			_localctx.joinBodyRet.addAll(((JoinBlockBodyContext)_localctx).b1.bodyRet);
			setState(407);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 7)) & ~0x3f) == 0 && ((1L << (_la - 7)) & -2303098610779750269L) != 0)) {
				{
				setState(402);
				((JoinBlockBodyContext)_localctx).p = pipeStatement();
				_localctx.joinBodyRet.add(((JoinBlockBodyContext)_localctx).p.pipeRet);
				setState(404);
				((JoinBlockBodyContext)_localctx).b2 = body();
				_localctx.joinBodyRet.addAll(((JoinBlockBodyContext)_localctx).b2.bodyRet);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PipeStatementContext extends ParserRuleContext {
		public PipeStatement pipeRet;
		public ExpressionContext assignee;
		public ExpressionContext assigned;
		public ExpressionContext pipeExp;
		public TerminalNode ASSIGN() { return getToken(SOACTParser.ASSIGN, 0); }
		public TerminalNode SEMICOLON() { return getToken(SOACTParser.SEMICOLON, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> PIPE_OP() { return getTokens(SOACTParser.PIPE_OP); }
		public TerminalNode PIPE_OP(int i) {
			return getToken(SOACTParser.PIPE_OP, i);
		}
		public PipeStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pipeStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterPipeStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitPipeStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitPipeStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PipeStatementContext pipeStatement() throws RecognitionException {
		PipeStatementContext _localctx = new PipeStatementContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_pipeStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(409);
			((PipeStatementContext)_localctx).assignee = expression(0);
			((PipeStatementContext)_localctx).pipeRet =  new PipeStatement(((PipeStatementContext)_localctx).assignee.expRet.getLine());
			     _localctx.pipeRet.setAssignee(((PipeStatementContext)_localctx).assignee.expRet);
			setState(411);
			match(ASSIGN);
			setState(412);
			((PipeStatementContext)_localctx).assigned = expression(0);
			_localctx.pipeRet.setAssigned(((PipeStatementContext)_localctx).assigned.expRet);
			setState(418); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(414);
				match(PIPE_OP);
				setState(415);
				((PipeStatementContext)_localctx).pipeExp = expression(0);
				_localctx.pipeRet.addPipeExp(((PipeStatementContext)_localctx).pipeExp.expRet);
				}
				}
				setState(420); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==PIPE_OP );
			setState(422);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MainContext extends ParserRuleContext {
		public Main mainRet;
		public Token m;
		public BodyContext b;
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public TerminalNode MAIN() { return getToken(SOACTParser.MAIN, 0); }
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public MainContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_main; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterMain(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitMain(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitMain(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MainContext main() throws RecognitionException {
		MainContext _localctx = new MainContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_main);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(424);
			((MainContext)_localctx).m = match(MAIN);
			setState(425);
			match(LPAR);
			setState(426);
			match(RPAR);
			setState(427);
			match(LBRACE);
			setState(428);
			((MainContext)_localctx).b = body();
			((MainContext)_localctx).mainRet =  new Main(((MainContext)_localctx).b.bodyRet); _localctx.mainRet.setLine((((MainContext)_localctx).m!=null?((MainContext)_localctx).m.getLine():0)); 
			setState(430);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BodyContext extends ParserRuleContext {
		public ArrayList<Statement> bodyRet;
		public ForLoopContext f1;
		public WhileLoopContext w1;
		public IfBlockContext i1;
		public JoinBlockContext j1;
		public StatementsContext s1;
		public ForLoopContext f2;
		public WhileLoopContext w2;
		public IfBlockContext i2;
		public JoinBlockContext j2;
		public StatementsContext s2;
		public List<ForLoopContext> forLoop() {
			return getRuleContexts(ForLoopContext.class);
		}
		public ForLoopContext forLoop(int i) {
			return getRuleContext(ForLoopContext.class,i);
		}
		public List<WhileLoopContext> whileLoop() {
			return getRuleContexts(WhileLoopContext.class);
		}
		public WhileLoopContext whileLoop(int i) {
			return getRuleContext(WhileLoopContext.class,i);
		}
		public List<IfBlockContext> ifBlock() {
			return getRuleContexts(IfBlockContext.class);
		}
		public IfBlockContext ifBlock(int i) {
			return getRuleContext(IfBlockContext.class,i);
		}
		public List<JoinBlockContext> joinBlock() {
			return getRuleContexts(JoinBlockContext.class);
		}
		public JoinBlockContext joinBlock(int i) {
			return getRuleContext(JoinBlockContext.class,i);
		}
		public List<StatementsContext> statements() {
			return getRuleContexts(StatementsContext.class);
		}
		public StatementsContext statements(int i) {
			return getRuleContext(StatementsContext.class,i);
		}
		public TerminalNode SEMICOLON() { return getToken(SOACTParser.SEMICOLON, 0); }
		public TerminalNode CONTINUE() { return getToken(SOACTParser.CONTINUE, 0); }
		public TerminalNode BREAK() { return getToken(SOACTParser.BREAK, 0); }
		public BodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BodyContext body() throws RecognitionException {
		BodyContext _localctx = new BodyContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_body);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			 ((BodyContext)_localctx).bodyRet =  new ArrayList<>(); 
			setState(450);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(448);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case FOR:
						{
						setState(433);
						((BodyContext)_localctx).f1 = forLoop();
						_localctx.bodyRet.add(((BodyContext)_localctx).f1.forRet);
						}
						break;
					case WHILE:
						{
						setState(436);
						((BodyContext)_localctx).w1 = whileLoop();
						_localctx.bodyRet.add(((BodyContext)_localctx).w1.whileRet);
						}
						break;
					case IF:
						{
						setState(439);
						((BodyContext)_localctx).i1 = ifBlock();
						_localctx.bodyRet.add(((BodyContext)_localctx).i1.ifRet);
						}
						break;
					case JOIN:
						{
						setState(442);
						((BodyContext)_localctx).j1 = joinBlock();
						_localctx.bodyRet.add(((BodyContext)_localctx).j1.joinRet);
						}
						break;
					case INT:
					case STRING:
					case SELF:
					case TRUE:
					case FALSE:
					case BOOLEAN:
					case TOUPPER:
					case TOLOWER:
					case LENGTH:
					case SET:
					case LIST:
					case REMOVE:
					case INCLUDE:
					case ADD:
					case PRINT:
					case REVERSE:
					case ID:
					case MINUS:
					case THROW:
					case NOT:
					case INCREMENT:
					case DECREMENT:
					case LPAR:
					case INT_VALUE:
					case IDENTIFIER:
					case STRING_VALUE:
						{
						setState(445);
						((BodyContext)_localctx).s1 = statements();
						_localctx.bodyRet.add(((BodyContext)_localctx).s1.statementRet);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					} 
				}
				setState(452);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			}
			setState(479);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==BREAK || _la==CONTINUE) {
				{
				{
				setState(455);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case CONTINUE:
					{
					{
					setState(453);
					match(CONTINUE);
					}
					}
					break;
				case BREAK:
					{
					{
					setState(454);
					match(BREAK);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(457);
				match(SEMICOLON);
				}
				setState(476);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						setState(474);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case FOR:
							{
							setState(459);
							((BodyContext)_localctx).f2 = forLoop();
							_localctx.bodyRet.add(((BodyContext)_localctx).f2.forRet);
							}
							break;
						case WHILE:
							{
							setState(462);
							((BodyContext)_localctx).w2 = whileLoop();
							_localctx.bodyRet.add(((BodyContext)_localctx).w2.whileRet);
							}
							break;
						case IF:
							{
							setState(465);
							((BodyContext)_localctx).i2 = ifBlock();
							_localctx.bodyRet.add(((BodyContext)_localctx).i2.ifRet);
							}
							break;
						case JOIN:
							{
							setState(468);
							((BodyContext)_localctx).j2 = joinBlock();
							_localctx.bodyRet.add(((BodyContext)_localctx).j2.joinRet);
							}
							break;
						case INT:
						case STRING:
						case SELF:
						case TRUE:
						case FALSE:
						case BOOLEAN:
						case TOUPPER:
						case TOLOWER:
						case LENGTH:
						case SET:
						case LIST:
						case REMOVE:
						case INCLUDE:
						case ADD:
						case PRINT:
						case REVERSE:
						case ID:
						case MINUS:
						case THROW:
						case NOT:
						case INCREMENT:
						case DECREMENT:
						case LPAR:
						case INT_VALUE:
						case IDENTIFIER:
						case STRING_VALUE:
							{
							setState(471);
							((BodyContext)_localctx).s2 = statements();
							_localctx.bodyRet.add(((BodyContext)_localctx).s2.statementRet);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						} 
					}
					setState(478);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
				}
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementsContext extends ParserRuleContext {
		public Statement statementRet;
		public InitStatementContext i;
		public AssignStatementContext a;
		public ExprStatementContext e;
		public ObserveStatementContext o;
		public ThrowStatementContext ts;
		public InitStatementContext initStatement() {
			return getRuleContext(InitStatementContext.class,0);
		}
		public AssignStatementContext assignStatement() {
			return getRuleContext(AssignStatementContext.class,0);
		}
		public ExprStatementContext exprStatement() {
			return getRuleContext(ExprStatementContext.class,0);
		}
		public ObserveStatementContext observeStatement() {
			return getRuleContext(ObserveStatementContext.class,0);
		}
		public ThrowStatementContext throwStatement() {
			return getRuleContext(ThrowStatementContext.class,0);
		}
		public StatementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterStatements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitStatements(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitStatements(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementsContext statements() throws RecognitionException {
		StatementsContext _localctx = new StatementsContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_statements);
		try {
			setState(496);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(481);
				((StatementsContext)_localctx).i = initStatement();
				((StatementsContext)_localctx).statementRet =  ((StatementsContext)_localctx).i.initRet;
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(484);
				((StatementsContext)_localctx).a = assignStatement();
				((StatementsContext)_localctx).statementRet =  ((StatementsContext)_localctx).a.assignRet;
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(487);
				((StatementsContext)_localctx).e = exprStatement();
				((StatementsContext)_localctx).statementRet =  ((StatementsContext)_localctx).e.expStatementRet;
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(490);
				((StatementsContext)_localctx).o = observeStatement();
				((StatementsContext)_localctx).statementRet =  ((StatementsContext)_localctx).o.observeRet;
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(493);
				((StatementsContext)_localctx).ts = throwStatement();
				 ((StatementsContext)_localctx).statementRet =  ((StatementsContext)_localctx).ts.throwStmtRet; 
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InitStatementContext extends ParserRuleContext {
		public InitStatement initRet;
		public InitContext i;
		public Token assign;
		public ConstructorCallContext c;
		public InitRecordContext r;
		public ExpressionContext e;
		public TerminalNode SEMICOLON() { return getToken(SOACTParser.SEMICOLON, 0); }
		public InitContext init() {
			return getRuleContext(InitContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(SOACTParser.ASSIGN, 0); }
		public ConstructorCallContext constructorCall() {
			return getRuleContext(ConstructorCallContext.class,0);
		}
		public InitRecordContext initRecord() {
			return getRuleContext(InitRecordContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public InitStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterInitStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitInitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitInitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitStatementContext initStatement() throws RecognitionException {
		InitStatementContext _localctx = new InitStatementContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_initStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			Expression assigned = null;
			setState(499);
			((InitStatementContext)_localctx).i = init();
			setState(512);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(500);
				((InitStatementContext)_localctx).assign = match(ASSIGN);
				setState(510);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,35,_ctx) ) {
				case 1:
					{
					setState(501);
					((InitStatementContext)_localctx).c = constructorCall();
					assigned = ((InitStatementContext)_localctx).c.constructRet;
					}
					break;
				case 2:
					{
					setState(504);
					((InitStatementContext)_localctx).r = initRecord();
					assigned = ((InitStatementContext)_localctx).r.recordRet;
					}
					break;
				case 3:
					{
					setState(507);
					((InitStatementContext)_localctx).e = expression(0);
					assigned = ((InitStatementContext)_localctx).e.expRet;
					}
					break;
				}
				}
			}

			((InitStatementContext)_localctx).initRet =  new InitStatement(((InitStatementContext)_localctx).i.varRet, assigned, ((InitStatementContext)_localctx).i.varRet.getLine());
			setState(515);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ThrowStatementContext extends ParserRuleContext {
		public ThrowStatement throwStmtRet;
		public Token t;
		public ExpressionContext e;
		public TerminalNode SEMICOLON() { return getToken(SOACTParser.SEMICOLON, 0); }
		public TerminalNode THROW() { return getToken(SOACTParser.THROW, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ThrowStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_throwStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterThrowStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitThrowStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitThrowStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ThrowStatementContext throwStatement() throws RecognitionException {
		ThrowStatementContext _localctx = new ThrowStatementContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_throwStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(517);
			((ThrowStatementContext)_localctx).t = match(THROW);
			setState(518);
			((ThrowStatementContext)_localctx).e = expression(0);
			setState(519);
			match(SEMICOLON);

			        ((ThrowStatementContext)_localctx).throwStmtRet =  new ThrowStatement(((ThrowStatementContext)_localctx).e.expRet);
			    _localctx.throwStmtRet.setLine((((ThrowStatementContext)_localctx).t!=null?((ThrowStatementContext)_localctx).t.getLine():0));
			    
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorCallContext extends ParserRuleContext {
		public ConstructorExpression constructRet;
		public Token def;
		public Token id;
		public ExpressionContext exp;
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public TerminalNode NEW() { return getToken(SOACTParser.NEW, 0); }
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ConstructorCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructorCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterConstructorCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitConstructorCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitConstructorCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstructorCallContext constructorCall() throws RecognitionException {
		ConstructorCallContext _localctx = new ConstructorCallContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_constructorCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(522);
			((ConstructorCallContext)_localctx).def = match(NEW);
			setState(523);
			((ConstructorCallContext)_localctx).id = match(IDENTIFIER);
			((ConstructorCallContext)_localctx).constructRet =  new ConstructorExpression(Identifier.createId((((ConstructorCallContext)_localctx).id!=null?((ConstructorCallContext)_localctx).id.getText():null) ,(((ConstructorCallContext)_localctx).id!=null?((ConstructorCallContext)_localctx).id.getLine():0)), (((ConstructorCallContext)_localctx).def!=null?((ConstructorCallContext)_localctx).def.getLine():0));
			setState(525);
			match(LPAR);
			setState(529);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 7)) & ~0x3f) == 0 && ((1L << (_la - 7)) & -2303098610779750269L) != 0)) {
				{
				setState(526);
				((ConstructorCallContext)_localctx).exp = expression(0);
				_localctx.constructRet.setArgs(((ConstructorCallContext)_localctx).exp.expRet);
				}
			}

			setState(531);
			match(RPAR);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InitRecordContext extends ParserRuleContext {
		public InitRecord recordRet;
		public Token name;
		public Token fi;
		public ExpressionContext fe;
		public Token lfi;
		public ExpressionContext lfe;
		public TerminalNode LBRACE() { return getToken(SOACTParser.LBRACE, 0); }
		public List<TerminalNode> COLON() { return getTokens(SOACTParser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(SOACTParser.COLON, i);
		}
		public TerminalNode RBRACE() { return getToken(SOACTParser.RBRACE, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(SOACTParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(SOACTParser.IDENTIFIER, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(SOACTParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(SOACTParser.COMMA, i);
		}
		public InitRecordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_initRecord; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterInitRecord(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitInitRecord(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitInitRecord(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InitRecordContext initRecord() throws RecognitionException {
		InitRecordContext _localctx = new InitRecordContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_initRecord);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(533);
			((InitRecordContext)_localctx).name = match(IDENTIFIER);
			((InitRecordContext)_localctx).recordRet =  new InitRecord(Identifier.createId((((InitRecordContext)_localctx).name!=null?((InitRecordContext)_localctx).name.getText():null) ,(((InitRecordContext)_localctx).name!=null?((InitRecordContext)_localctx).name.getLine():0)), (((InitRecordContext)_localctx).name!=null?((InitRecordContext)_localctx).name.getLine():0));
			setState(535);
			match(LBRACE);
			setState(545);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,38,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(536);
					((InitRecordContext)_localctx).fi = match(IDENTIFIER);
					_localctx.recordRet.addFieldName(Identifier.createId((((InitRecordContext)_localctx).fi!=null?((InitRecordContext)_localctx).fi.getText():null) ,(((InitRecordContext)_localctx).fi!=null?((InitRecordContext)_localctx).fi.getLine():0)));
					setState(538);
					match(COLON);
					setState(539);
					((InitRecordContext)_localctx).fe = expression(0);
					_localctx.recordRet.addFieldValue(((InitRecordContext)_localctx).fe.expRet);
					setState(541);
					match(COMMA);
					}
					} 
				}
				setState(547);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,38,_ctx);
			}
			setState(548);
			((InitRecordContext)_localctx).lfi = match(IDENTIFIER);
			_localctx.recordRet.addFieldName(Identifier.createId((((InitRecordContext)_localctx).lfi!=null?((InitRecordContext)_localctx).lfi.getText():null) ,(((InitRecordContext)_localctx).lfi!=null?((InitRecordContext)_localctx).lfi.getLine():0)));
			setState(550);
			match(COLON);
			setState(551);
			((InitRecordContext)_localctx).lfe = expression(0);
			_localctx.recordRet.addFieldValue(((InitRecordContext)_localctx).lfe.expRet);
			setState(553);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignStatementContext extends ParserRuleContext {
		public AssignmentStatement assignRet;
		public Token id;
		public Token SELF;
		public Token id2;
		public Token id3;
		public Token assign;
		public ExpressionContext exp;
		public TerminalNode SEMICOLON() { return getToken(SOACTParser.SEMICOLON, 0); }
		public TerminalNode ASSIGN() { return getToken(SOACTParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SELF() { return getToken(SOACTParser.SELF, 0); }
		public List<TerminalNode> DOT() { return getTokens(SOACTParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(SOACTParser.DOT, i);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(SOACTParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(SOACTParser.IDENTIFIER, i);
		}
		public ArrayIndexContext arrayIndex() {
			return getRuleContext(ArrayIndexContext.class,0);
		}
		public TerminalNode NEW() { return getToken(SOACTParser.NEW, 0); }
		public AssignStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterAssignStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitAssignStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitAssignStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignStatementContext assignStatement() throws RecognitionException {
		AssignStatementContext _localctx = new AssignStatementContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_assignStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			((AssignStatementContext)_localctx).assignRet =  new AssignmentStatement();
			setState(562);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				{
				setState(556);
				((AssignStatementContext)_localctx).id = match(IDENTIFIER);
				_localctx.assignRet.setLine((((AssignStatementContext)_localctx).id!=null?((AssignStatementContext)_localctx).id.getLine():0));
				                      _localctx.assignRet.addIdentifier(Identifier.createId((((AssignStatementContext)_localctx).id!=null?((AssignStatementContext)_localctx).id.getText():null) ,(((AssignStatementContext)_localctx).id!=null?((AssignStatementContext)_localctx).id.getLine():0)));
				}
				break;
			case SELF:
				{
				setState(558);
				((AssignStatementContext)_localctx).SELF = match(SELF);
				setState(559);
				match(DOT);
				setState(560);
				((AssignStatementContext)_localctx).id2 = match(IDENTIFIER);
				_localctx.assignRet.setLine((((AssignStatementContext)_localctx).SELF!=null?((AssignStatementContext)_localctx).SELF.getLine():0));
				                                                 _localctx.assignRet.addIdentifier(Identifier.createId((((AssignStatementContext)_localctx).id2!=null?((AssignStatementContext)_localctx).id2.getText():null) ,(((AssignStatementContext)_localctx).id2!=null?((AssignStatementContext)_localctx).id2.getLine():0)));
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(569);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==DOT) {
				{
				{
				setState(564);
				match(DOT);
				setState(565);
				((AssignStatementContext)_localctx).id3 = match(IDENTIFIER);
				_localctx.assignRet.addIdentifier(Identifier.createId((((AssignStatementContext)_localctx).id3!=null?((AssignStatementContext)_localctx).id3.getText():null) ,(((AssignStatementContext)_localctx).id3!=null?((AssignStatementContext)_localctx).id3.getLine():0)));
				}
				}
				setState(571);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(573);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LBRACK) {
				{
				setState(572);
				arrayIndex();
				}
			}

			setState(575);
			((AssignStatementContext)_localctx).assign = match(ASSIGN);
			setState(577);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NEW) {
				{
				setState(576);
				match(NEW);
				}
			}

			setState(579);
			((AssignStatementContext)_localctx).exp = expression(0);
			_localctx.assignRet.setAssigned(((AssignStatementContext)_localctx).exp.expRet);
			setState(581);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprStatementContext extends ParserRuleContext {
		public ExpressionStatement expStatementRet;
		public ExpressionContext exp;
		public TerminalNode SEMICOLON() { return getToken(SOACTParser.SEMICOLON, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ExprStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterExprStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitExprStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitExprStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprStatementContext exprStatement() throws RecognitionException {
		ExprStatementContext _localctx = new ExprStatementContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_exprStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(583);
			((ExprStatementContext)_localctx).exp = expression(0);
			((ExprStatementContext)_localctx).expStatementRet =  new ExpressionStatement(((ExprStatementContext)_localctx).exp.expRet, ((ExprStatementContext)_localctx).exp.expRet.getLine());
			setState(585);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObserveStatementContext extends ParserRuleContext {
		public ObserveStatement observeRet;
		public Token id1;
		public Token s;
		public Token id;
		public ExpressionContext exp;
		public AccesslevelsContext a;
		public List<TerminalNode> LPAR() { return getTokens(SOACTParser.LPAR); }
		public TerminalNode LPAR(int i) {
			return getToken(SOACTParser.LPAR, i);
		}
		public List<TerminalNode> RPAR() { return getTokens(SOACTParser.RPAR); }
		public TerminalNode RPAR(int i) {
			return getToken(SOACTParser.RPAR, i);
		}
		public TerminalNode OBSERVERS() { return getToken(SOACTParser.OBSERVERS, 0); }
		public TerminalNode SEMICOLON() { return getToken(SOACTParser.SEMICOLON, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(SOACTParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(SOACTParser.IDENTIFIER, i);
		}
		public AccesslevelsContext accesslevels() {
			return getRuleContext(AccesslevelsContext.class,0);
		}
		public TerminalNode DOT() { return getToken(SOACTParser.DOT, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SELF() { return getToken(SOACTParser.SELF, 0); }
		public ObserveStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_observeStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterObserveStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitObserveStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitObserveStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObserveStatementContext observeStatement() throws RecognitionException {
		ObserveStatementContext _localctx = new ObserveStatementContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_observeStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			int line = -1;
			     ((ObserveStatementContext)_localctx).observeRet =  new ObserveStatement();
			setState(595);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,44,_ctx) ) {
			case 1:
				{
				setState(592);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case IDENTIFIER:
					{
					setState(588);
					((ObserveStatementContext)_localctx).id1 = match(IDENTIFIER);
					line = (((ObserveStatementContext)_localctx).id1!=null?((ObserveStatementContext)_localctx).id1.getLine():0);
					                          _localctx.observeRet.addId(Identifier.createId((((ObserveStatementContext)_localctx).id1!=null?((ObserveStatementContext)_localctx).id1.getText():null), (((ObserveStatementContext)_localctx).id1!=null?((ObserveStatementContext)_localctx).id1.getLine():0)));
					}
					break;
				case SELF:
					{
					setState(590);
					((ObserveStatementContext)_localctx).s = match(SELF);
					line = (((ObserveStatementContext)_localctx).s!=null?((ObserveStatementContext)_localctx).s.getLine():0);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(594);
				match(DOT);
				}
				break;
			}
			setState(597);
			((ObserveStatementContext)_localctx).id = match(IDENTIFIER);
			if(line == -1)
			                         line = (((ObserveStatementContext)_localctx).id!=null?((ObserveStatementContext)_localctx).id.getLine():0);
			                     _localctx.observeRet.setLine(line);
			                     _localctx.observeRet.addId(Identifier.createId((((ObserveStatementContext)_localctx).id1!=null?((ObserveStatementContext)_localctx).id1.getText():null), (((ObserveStatementContext)_localctx).id1!=null?((ObserveStatementContext)_localctx).id1.getLine():0)));
			setState(599);
			match(LPAR);
			setState(603);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 7)) & ~0x3f) == 0 && ((1L << (_la - 7)) & -2303098610779750269L) != 0)) {
				{
				setState(600);
				((ObserveStatementContext)_localctx).exp = expression(0);
				_localctx.observeRet.setArgs(((ObserveStatementContext)_localctx).exp.expRet);
				}
			}

			setState(605);
			match(RPAR);
			setState(606);
			match(OBSERVERS);
			setState(607);
			match(LPAR);
			setState(608);
			((ObserveStatementContext)_localctx).a = accesslevels();
			_localctx.observeRet.setObservers(((ObserveStatementContext)_localctx).a.accessLevelsRet);
			setState(610);
			match(RPAR);
			setState(611);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionListContext extends ParserRuleContext {
		public Expression expressionRet;
		public ExpressionContext e1;
		public ExpressionContext e2;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(SOACTParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(SOACTParser.COMMA, i);
		}
		public ExpressionListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterExpressionList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitExpressionList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitExpressionList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionListContext expressionList() throws RecognitionException {
		ExpressionListContext _localctx = new ExpressionListContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_expressionList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			 ((ExpressionListContext)_localctx).expressionRet =  new ExpressionList(); 
			setState(614);
			((ExpressionListContext)_localctx).e1 = expression(0);
			 ((ExpressionListContext)_localctx).expressionRet =  ((ExpressionListContext)_localctx).e1.expRet; 
			setState(622);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(616);
				match(COMMA);
				setState(617);
				((ExpressionListContext)_localctx).e2 = expression(0);

				        if (_localctx.expressionRet instanceof ExpressionList) {
				            ((ExpressionList) _localctx.expressionRet).add(((ExpressionListContext)_localctx).e2.expRet);
				        } else {
				            ((ExpressionListContext)_localctx).expressionRet =  new ExpressionList(_localctx.expressionRet);
				            _localctx.expressionRet.add(((ExpressionListContext)_localctx).e2.expRet);

				        }
				    
				}
				}
				setState(624);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public Expression expRet;
		public ExpressionContext e1;
		public ExpressionContext e2;
		public ExpressionContext e4;
		public ExpressionContext e10;
		public ExpressionContext e12;
		public ExpressionContext e14;
		public ExpressionContext e16;
		public ExpressionContext e18;
		public ExpressionContext e20;
		public Token para;
		public ExpressionContext e6;
		public Token un;
		public ExpressionContext e7;
		public Token un_;
		public ExpressionContext e8;
		public Token excla;
		public ExpressionContext e9;
		public PrimaryExpressionContext primary;
		public ExpressionContext e5;
		public Token op;
		public ExpressionContext e11;
		public ExpressionContext e13;
		public ExpressionContext e15;
		public ExpressionContext e17;
		public ExpressionContext e19;
		public ExpressionContext e21;
		public ExpressionContext e3;
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode INCREMENT() { return getToken(SOACTParser.INCREMENT, 0); }
		public TerminalNode DECREMENT() { return getToken(SOACTParser.DECREMENT, 0); }
		public TerminalNode MINUS() { return getToken(SOACTParser.MINUS, 0); }
		public TerminalNode NOT() { return getToken(SOACTParser.NOT, 0); }
		public PrimaryExpressionContext primaryExpression() {
			return getRuleContext(PrimaryExpressionContext.class,0);
		}
		public TerminalNode DOT() { return getToken(SOACTParser.DOT, 0); }
		public TerminalNode MULT() { return getToken(SOACTParser.MULT, 0); }
		public TerminalNode DIVIDE() { return getToken(SOACTParser.DIVIDE, 0); }
		public TerminalNode MOD() { return getToken(SOACTParser.MOD, 0); }
		public TerminalNode PLUS() { return getToken(SOACTParser.PLUS, 0); }
		public TerminalNode LESS_THAN() { return getToken(SOACTParser.LESS_THAN, 0); }
		public TerminalNode GREATER_THAN() { return getToken(SOACTParser.GREATER_THAN, 0); }
		public TerminalNode GREATER_EQUAL() { return getToken(SOACTParser.GREATER_EQUAL, 0); }
		public TerminalNode LESS_EQUAL() { return getToken(SOACTParser.LESS_EQUAL, 0); }
		public TerminalNode EQUAL() { return getToken(SOACTParser.EQUAL, 0); }
		public TerminalNode NOT_EQUAL() { return getToken(SOACTParser.NOT_EQUAL, 0); }
		public TerminalNode AND() { return getToken(SOACTParser.AND, 0); }
		public TerminalNode OR() { return getToken(SOACTParser.OR, 0); }
		public TerminalNode LBRACK() { return getToken(SOACTParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(SOACTParser.RBRACK, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 70;
		enterRecursionRule(_localctx, 70, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(646);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LPAR:
				{
				setState(626);
				((ExpressionContext)_localctx).para = match(LPAR);
				setState(627);
				((ExpressionContext)_localctx).e6 = expression(0);
				setState(628);
				match(RPAR);

				        ((ExpressionContext)_localctx).expRet =  ((ExpressionContext)_localctx).e6.expRet;
				        _localctx.expRet.setLine((((ExpressionContext)_localctx).para!=null?((ExpressionContext)_localctx).para.getLine():0));
				    
				}
				break;
			case INCREMENT:
			case DECREMENT:
				{
				setState(631);
				((ExpressionContext)_localctx).un = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==INCREMENT || _la==DECREMENT) ) {
					((ExpressionContext)_localctx).un = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(632);
				((ExpressionContext)_localctx).e7 = expression(10);

				        String opText = (((ExpressionContext)_localctx).un!=null?((ExpressionContext)_localctx).un.getText():null);
				        UnaryOperator op = (opText.equals("++")) ? UnaryOperator.PRE_INC : UnaryOperator.PRE_DEC;
				        ((ExpressionContext)_localctx).expRet =  new UnaryExpression(((ExpressionContext)_localctx).e7.expRet, op);
				        _localctx.expRet.setLine((((ExpressionContext)_localctx).un!=null?((ExpressionContext)_localctx).un.getLine():0));
				    
				}
				break;
			case MINUS:
				{
				setState(635);
				((ExpressionContext)_localctx).un_ = match(MINUS);
				setState(636);
				((ExpressionContext)_localctx).e8 = expression(9);

				        ((ExpressionContext)_localctx).expRet =  new UnaryExpression(((ExpressionContext)_localctx).e8.expRet, UnaryOperator.MINUS);
				        _localctx.expRet.setLine((((ExpressionContext)_localctx).un_!=null?((ExpressionContext)_localctx).un_.getLine():0));
				    
				}
				break;
			case NOT:
				{
				setState(639);
				((ExpressionContext)_localctx).excla = match(NOT);
				setState(640);
				((ExpressionContext)_localctx).e9 = expression(8);

				        ((ExpressionContext)_localctx).expRet =  new UnaryExpression(((ExpressionContext)_localctx).e9.expRet, UnaryOperator.NOT);
				        _localctx.expRet.setLine((((ExpressionContext)_localctx).excla!=null?((ExpressionContext)_localctx).excla.getLine():0));
				    
				}
				break;
			case SELF:
			case TRUE:
			case FALSE:
			case TOUPPER:
			case TOLOWER:
			case LENGTH:
			case REMOVE:
			case INCLUDE:
			case ADD:
			case PRINT:
			case REVERSE:
			case INT_VALUE:
			case IDENTIFIER:
			case STRING_VALUE:
				{
				setState(643);
				((ExpressionContext)_localctx).primary = primaryExpression();

				        ((ExpressionContext)_localctx).expRet =  ((ExpressionContext)_localctx).primary.primaryExpRet;
				        _localctx.expRet.setLine(((ExpressionContext)_localctx).primary.primaryExpRet.getLine());
				    
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(699);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,50,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(697);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,49,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e4 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(648);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(649);
						match(DOT);
						setState(650);
						((ExpressionContext)_localctx).e5 = expression(13);

						                  ((ExpressionContext)_localctx).expRet =  new AccessExpression(((ExpressionContext)_localctx).e4.expRet, ((ExpressionContext)_localctx).e5.expRet);
						                  _localctx.expRet.setLine(((ExpressionContext)_localctx).e4.expRet.getLine());
						              
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e10 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(653);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(654);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 30786325577728L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(655);
						((ExpressionContext)_localctx).e11 = expression(8);

						                  String opText = (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null);
						                  BinaryOperator op = (opText.equals("*")) ? BinaryOperator.MULT :
						                      (opText.equals("/")) ? BinaryOperator.DIVIDE : BinaryOperator.MOD;
						                  ((ExpressionContext)_localctx).expRet =  new BinaryExpression(((ExpressionContext)_localctx).e10.expRet, ((ExpressionContext)_localctx).e11.expRet, op);
						                  _localctx.expRet.setLine(((ExpressionContext)_localctx).e10.expRet.getLine());
						              
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e12 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(658);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(659);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(660);
						((ExpressionContext)_localctx).e13 = expression(7);

						                  String opText = (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null);
						                  BinaryOperator op = (opText.equals("+")) ? BinaryOperator.PLUS : BinaryOperator.MINUS;
						                  ((ExpressionContext)_localctx).expRet =  new BinaryExpression(((ExpressionContext)_localctx).e12.expRet, ((ExpressionContext)_localctx).e13.expRet, op);
						                  _localctx.expRet.setLine(((ExpressionContext)_localctx).e12.expRet.getLine());
						              
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e14 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(663);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(664);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 49)) & ~0x3f) == 0 && ((1L << (_la - 49)) & 50331651L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(665);
						((ExpressionContext)_localctx).e15 = expression(6);

						                  BinaryOperator opType = switch ((((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)) {
						                      case ">" -> BinaryOperator.GREATER_THAN;
						                      case "<" -> BinaryOperator.LESS_THAN;
						                      case ">=" -> BinaryOperator.GREATER_EQUAL;
						                      case "<=" -> BinaryOperator.LESS_EQUAL;
						                      default -> null;
						                  };
						                  ((ExpressionContext)_localctx).expRet =  new BinaryExpression(((ExpressionContext)_localctx).e14.expRet, ((ExpressionContext)_localctx).e15.expRet, opType);
						                  _localctx.expRet.setLine(((ExpressionContext)_localctx).e14.expRet.getLine());
						              
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e16 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(668);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(669);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==EQUAL || _la==NOT_EQUAL) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(670);
						((ExpressionContext)_localctx).e17 = expression(5);

						                  String opText = (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null);
						                  BinaryOperator op = (opText.equals("==")) ? BinaryOperator.EQUAL : BinaryOperator.NOT_EQUAL;
						                  ((ExpressionContext)_localctx).expRet =  new BinaryExpression(((ExpressionContext)_localctx).e16.expRet, ((ExpressionContext)_localctx).e17.expRet, op);
						                  _localctx.expRet.setLine(((ExpressionContext)_localctx).e16.expRet.getLine());
						              
						}
						break;
					case 6:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e18 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(673);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(674);
						((ExpressionContext)_localctx).op = match(AND);
						setState(675);
						((ExpressionContext)_localctx).e19 = expression(4);

						                  ((ExpressionContext)_localctx).expRet =  new BinaryExpression(((ExpressionContext)_localctx).e18.expRet, ((ExpressionContext)_localctx).e19.expRet, BinaryOperator.AND);
						                  _localctx.expRet.setLine(((ExpressionContext)_localctx).e18.expRet.getLine());
						              
						}
						break;
					case 7:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e20 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(678);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(679);
						((ExpressionContext)_localctx).op = match(OR);
						setState(680);
						((ExpressionContext)_localctx).e21 = expression(3);

						                  ((ExpressionContext)_localctx).expRet =  new BinaryExpression(((ExpressionContext)_localctx).e20.expRet, ((ExpressionContext)_localctx).e21.expRet, BinaryOperator.OR);
						                  _localctx.expRet.setLine(((ExpressionContext)_localctx).e20.expRet.getLine());
						              
						}
						break;
					case 8:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(683);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(688);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case INCREMENT:
							{
							setState(684);
							match(INCREMENT);
							 ((ExpressionContext)_localctx).expRet =  new UnaryExpression(((ExpressionContext)_localctx).e1.expRet, UnaryOperator.POST_INC); 
							}
							break;
						case DECREMENT:
							{
							setState(686);
							match(DECREMENT);
							 ((ExpressionContext)_localctx).expRet =  new UnaryExpression(((ExpressionContext)_localctx).e1.expRet, UnaryOperator.POST_DEC); 
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						 _localctx.expRet.setLine(((ExpressionContext)_localctx).e1.expRet.getLine()); 
						}
						break;
					case 9:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e2 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(691);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(692);
						match(LBRACK);
						setState(693);
						((ExpressionContext)_localctx).e3 = expression(0);
						setState(694);
						match(RBRACK);

						                  ((ExpressionContext)_localctx).expRet =  new BinaryExpression(((ExpressionContext)_localctx).e2.expRet, ((ExpressionContext)_localctx).e3.expRet, BinaryOperator.INDEXING);
						                  _localctx.expRet.setLine(((ExpressionContext)_localctx).e2.expRet.getLine());
						              
						}
						break;
					}
					} 
				}
				setState(701);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,50,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExpressionContext extends ParserRuleContext {
		public Expression primaryExpRet;
		public PrimitivesValsContext p;
		public HandlerCallContext h;
		public CustomPrimAccessContext c;
		public Token i;
		public Token s;
		public PrimitivesValsContext primitivesVals() {
			return getRuleContext(PrimitivesValsContext.class,0);
		}
		public HandlerCallContext handlerCall() {
			return getRuleContext(HandlerCallContext.class,0);
		}
		public CustomPrimAccessContext customPrimAccess() {
			return getRuleContext(CustomPrimAccessContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public TerminalNode SELF() { return getToken(SOACTParser.SELF, 0); }
		public PrimaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primaryExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterPrimaryExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitPrimaryExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitPrimaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryExpressionContext primaryExpression() throws RecognitionException {
		PrimaryExpressionContext _localctx = new PrimaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_primaryExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(715);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,51,_ctx) ) {
			case 1:
				{
				setState(702);
				((PrimaryExpressionContext)_localctx).p = primitivesVals();
				 ((PrimaryExpressionContext)_localctx).primaryExpRet =  ((PrimaryExpressionContext)_localctx).p.valRet; 
				}
				break;
			case 2:
				{
				setState(705);
				((PrimaryExpressionContext)_localctx).h = handlerCall();
				 ((PrimaryExpressionContext)_localctx).primaryExpRet =  ((PrimaryExpressionContext)_localctx).h.callExpRet; 
				}
				break;
			case 3:
				{
				setState(708);
				((PrimaryExpressionContext)_localctx).c = customPrimAccess();
				 ((PrimaryExpressionContext)_localctx).primaryExpRet =  ((PrimaryExpressionContext)_localctx).c.customPrimAccessRet; 
				}
				break;
			case 4:
				{
				setState(711);
				((PrimaryExpressionContext)_localctx).i = match(IDENTIFIER);

				              Expression idExp = Identifier.createId((((PrimaryExpressionContext)_localctx).i!=null?((PrimaryExpressionContext)_localctx).i.getText():null), (((PrimaryExpressionContext)_localctx).i!=null?((PrimaryExpressionContext)_localctx).i.getLine():0));
				              idExp.setLine((((PrimaryExpressionContext)_localctx).i!=null?((PrimaryExpressionContext)_localctx).i.getLine():0));
				              ((PrimaryExpressionContext)_localctx).primaryExpRet =  idExp;
				      
				}
				break;
			case 5:
				{
				setState(713);
				((PrimaryExpressionContext)_localctx).s = match(SELF);
				 ((PrimaryExpressionContext)_localctx).primaryExpRet =  new SelfExpression(); 
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CustomPrimAccessContext extends ParserRuleContext {
		public CustomPrimAccessExpression customPrimAccessRet;
		public Token id1;
		public Token id2;
		public List<TerminalNode> COLON() { return getTokens(SOACTParser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(SOACTParser.COLON, i);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(SOACTParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(SOACTParser.IDENTIFIER, i);
		}
		public CustomPrimAccessContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_customPrimAccess; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterCustomPrimAccess(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitCustomPrimAccess(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitCustomPrimAccess(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CustomPrimAccessContext customPrimAccess() throws RecognitionException {
		CustomPrimAccessContext _localctx = new CustomPrimAccessContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_customPrimAccess);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(717);
			((CustomPrimAccessContext)_localctx).id1 = match(IDENTIFIER);
			setState(718);
			match(COLON);
			setState(719);
			match(COLON);
			setState(720);
			((CustomPrimAccessContext)_localctx).id2 = match(IDENTIFIER);

			    ((CustomPrimAccessContext)_localctx).customPrimAccessRet =  new CustomPrimAccessExpression(
			        Identifier.createId((((CustomPrimAccessContext)_localctx).id1!=null?((CustomPrimAccessContext)_localctx).id1.getText():null), (((CustomPrimAccessContext)_localctx).id1!=null?((CustomPrimAccessContext)_localctx).id1.getLine():0)),
			        Identifier.createId((((CustomPrimAccessContext)_localctx).id2!=null?((CustomPrimAccessContext)_localctx).id2.getText():null), (((CustomPrimAccessContext)_localctx).id2!=null?((CustomPrimAccessContext)_localctx).id2.getLine():0)));
			    _localctx.customPrimAccessRet.setLine((((CustomPrimAccessContext)_localctx).id1!=null?((CustomPrimAccessContext)_localctx).id1.getLine():0));
			    
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HandlerCallContext extends ParserRuleContext {
		public CallExpression callExpRet;
		public Token p;
		public Token tl;
		public Token tu;
		public Token rv;
		public Token a;
		public Token i;
		public Token rm;
		public Token l;
		public Token id;
		public ExpressionListContext exp;
		public TerminalNode LPAR() { return getToken(SOACTParser.LPAR, 0); }
		public TerminalNode RPAR() { return getToken(SOACTParser.RPAR, 0); }
		public TerminalNode IDENTIFIER() { return getToken(SOACTParser.IDENTIFIER, 0); }
		public ExpressionListContext expressionList() {
			return getRuleContext(ExpressionListContext.class,0);
		}
		public TerminalNode PRINT() { return getToken(SOACTParser.PRINT, 0); }
		public TerminalNode TOLOWER() { return getToken(SOACTParser.TOLOWER, 0); }
		public TerminalNode TOUPPER() { return getToken(SOACTParser.TOUPPER, 0); }
		public TerminalNode REVERSE() { return getToken(SOACTParser.REVERSE, 0); }
		public TerminalNode ADD() { return getToken(SOACTParser.ADD, 0); }
		public TerminalNode INCLUDE() { return getToken(SOACTParser.INCLUDE, 0); }
		public TerminalNode REMOVE() { return getToken(SOACTParser.REMOVE, 0); }
		public TerminalNode LENGTH() { return getToken(SOACTParser.LENGTH, 0); }
		public HandlerCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_handlerCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterHandlerCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitHandlerCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitHandlerCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HandlerCallContext handlerCall() throws RecognitionException {
		HandlerCallContext _localctx = new HandlerCallContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_handlerCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			 ((HandlerCallContext)_localctx).callExpRet =  new CallExpression();
			setState(742);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PRINT:
				{
				{
				setState(724);
				((HandlerCallContext)_localctx).p = match(PRINT);

				        _localctx.callExpRet.setLine(((HandlerCallContext)_localctx).p.getLine());
				        _localctx.callExpRet.setHandlerName((((HandlerCallContext)_localctx).p!=null?((HandlerCallContext)_localctx).p.getText():null));
				        
				}
				}
				break;
			case TOLOWER:
				{
				{
				setState(726);
				((HandlerCallContext)_localctx).tl = match(TOLOWER);

				        _localctx.callExpRet.setLine(((HandlerCallContext)_localctx).tl.getLine());
				        _localctx.callExpRet.setHandlerName((((HandlerCallContext)_localctx).tl!=null?((HandlerCallContext)_localctx).tl.getText():null));

				        
				}
				}
				break;
			case TOUPPER:
				{
				{
				setState(728);
				((HandlerCallContext)_localctx).tu = match(TOUPPER);

				        _localctx.callExpRet.setLine(((HandlerCallContext)_localctx).tu.getLine());
				        _localctx.callExpRet.setHandlerName((((HandlerCallContext)_localctx).tu!=null?((HandlerCallContext)_localctx).tu.getText():null));

				        
				}
				}
				break;
			case REVERSE:
				{
				{
				setState(730);
				((HandlerCallContext)_localctx).rv = match(REVERSE);

				        _localctx.callExpRet.setLine(((HandlerCallContext)_localctx).rv.getLine());
				        _localctx.callExpRet.setHandlerName((((HandlerCallContext)_localctx).rv!=null?((HandlerCallContext)_localctx).rv.getText():null));

				        
				}
				}
				break;
			case ADD:
				{
				{
				setState(732);
				((HandlerCallContext)_localctx).a = match(ADD);

				        _localctx.callExpRet.setLine(((HandlerCallContext)_localctx).a.getLine());
				        _localctx.callExpRet.setHandlerName((((HandlerCallContext)_localctx).a!=null?((HandlerCallContext)_localctx).a.getText():null));

				        
				}
				}
				break;
			case INCLUDE:
				{
				{
				setState(734);
				((HandlerCallContext)_localctx).i = match(INCLUDE);

				        _localctx.callExpRet.setLine(((HandlerCallContext)_localctx).i.getLine());
				        _localctx.callExpRet.setHandlerName((((HandlerCallContext)_localctx).i!=null?((HandlerCallContext)_localctx).i.getText():null));
				        
				}
				}
				break;
			case REMOVE:
				{
				{
				setState(736);
				((HandlerCallContext)_localctx).rm = match(REMOVE);

				        _localctx.callExpRet.setLine(((HandlerCallContext)_localctx).rm.getLine());
				        _localctx.callExpRet.setHandlerName((((HandlerCallContext)_localctx).rm!=null?((HandlerCallContext)_localctx).rm.getText():null));
				        
				}
				}
				break;
			case LENGTH:
				{
				{
				setState(738);
				((HandlerCallContext)_localctx).l = match(LENGTH);

				        _localctx.callExpRet.setLine(((HandlerCallContext)_localctx).l.getLine());
				        _localctx.callExpRet.setHandlerName((((HandlerCallContext)_localctx).l!=null?((HandlerCallContext)_localctx).l.getText():null));
				        
				}
				}
				break;
			case IDENTIFIER:
				{
				setState(740);
				((HandlerCallContext)_localctx).id = match(IDENTIFIER);

				        _localctx.callExpRet.setLine(((HandlerCallContext)_localctx).id.getLine());
				        _localctx.callExpRet.setIdentifier(Identifier.createId((((HandlerCallContext)_localctx).id!=null?((HandlerCallContext)_localctx).id.getText():null), (((HandlerCallContext)_localctx).id!=null?((HandlerCallContext)_localctx).id.getLine():0)));

				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(744);
			match(LPAR);
			setState(748);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 7)) & ~0x3f) == 0 && ((1L << (_la - 7)) & -2303098610779750269L) != 0)) {
				{
				setState(745);
				((HandlerCallContext)_localctx).exp = expressionList();
				_localctx.callExpRet.setExpressions(((HandlerCallContext)_localctx).exp.expressionRet);
				}
			}

			setState(750);
			match(RPAR);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimitivesValsContext extends ParserRuleContext {
		public Expression valRet;
		public Token i;
		public Token s;
		public Token t;
		public Token f;
		public TerminalNode INT_VALUE() { return getToken(SOACTParser.INT_VALUE, 0); }
		public TerminalNode STRING_VALUE() { return getToken(SOACTParser.STRING_VALUE, 0); }
		public TerminalNode TRUE() { return getToken(SOACTParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(SOACTParser.FALSE, 0); }
		public PrimitivesValsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primitivesVals; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).enterPrimitivesVals(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SOACTListener ) ((SOACTListener)listener).exitPrimitivesVals(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SOACTVisitor ) return ((SOACTVisitor<? extends T>)visitor).visitPrimitivesVals(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimitivesValsContext primitivesVals() throws RecognitionException {
		PrimitivesValsContext _localctx = new PrimitivesValsContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_primitivesVals);
		try {
			setState(760);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT_VALUE:
				enterOuterAlt(_localctx, 1);
				{
				setState(752);
				((PrimitivesValsContext)_localctx).i = match(INT_VALUE);
				((PrimitivesValsContext)_localctx).valRet =  new IntValue((((PrimitivesValsContext)_localctx).i!=null?Integer.valueOf(((PrimitivesValsContext)_localctx).i.getText()):0));_localctx.valRet.setLine((((PrimitivesValsContext)_localctx).i!=null?((PrimitivesValsContext)_localctx).i.getLine():0));
				}
				break;
			case STRING_VALUE:
				enterOuterAlt(_localctx, 2);
				{
				setState(754);
				((PrimitivesValsContext)_localctx).s = match(STRING_VALUE);
				((PrimitivesValsContext)_localctx).valRet =  new StringValue((((PrimitivesValsContext)_localctx).s!=null?((PrimitivesValsContext)_localctx).s.getText():null)); _localctx.valRet.setLine((((PrimitivesValsContext)_localctx).s!=null?((PrimitivesValsContext)_localctx).s.getLine():0));
				}
				break;
			case TRUE:
				enterOuterAlt(_localctx, 3);
				{
				setState(756);
				((PrimitivesValsContext)_localctx).t = match(TRUE);
				((PrimitivesValsContext)_localctx).valRet =  new BoolValue(true); _localctx.valRet.setLine((((PrimitivesValsContext)_localctx).t!=null?((PrimitivesValsContext)_localctx).t.getLine():0));
				}
				break;
			case FALSE:
				enterOuterAlt(_localctx, 4);
				{
				setState(758);
				((PrimitivesValsContext)_localctx).f = match(FALSE);
				((PrimitivesValsContext)_localctx).valRet =  new BoolValue(false); _localctx.valRet.setLine((((PrimitivesValsContext)_localctx).f!=null?((PrimitivesValsContext)_localctx).f.getLine():0));
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 35:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 12);
		case 1:
			return precpred(_ctx, 7);
		case 2:
			return precpred(_ctx, 6);
		case 3:
			return precpred(_ctx, 5);
		case 4:
			return precpred(_ctx, 4);
		case 5:
			return precpred(_ctx, 3);
		case 6:
			return precpred(_ctx, 2);
		case 7:
			return precpred(_ctx, 14);
		case 8:
			return precpred(_ctx, 13);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001J\u02fb\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0005\u0000X\b\u0000\n\u0000\f\u0000[\t\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0004\u0001h\b\u0001\u000b"+
		"\u0001\f\u0001i\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002u\b"+
		"\u0002\n\u0002\f\u0002x\t\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003"+
		"\u0002}\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002\u0082"+
		"\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002\u0087\b\u0002"+
		"\n\u0002\f\u0002\u008a\t\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005"+
		"\u0003\u0095\b\u0003\n\u0003\f\u0003\u0098\t\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0003\u0004\u00a8\b\u0004\u0001\u0004\u0001\u0004\u0005\u0004\u00ac\b"+
		"\u0004\n\u0004\f\u0004\u00af\t\u0004\u0001\u0004\u0001\u0004\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005"+
		"\u00b9\b\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00c3\b\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0003\u0007\u00d4\b\u0007\u0001\b\u0001\b\u0003"+
		"\b\u00d8\b\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00e6\b\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003"+
		"\n\u00f3\b\n\u0001\n\u0001\n\u0001\n\u0003\n\u00f8\b\n\u0001\n\u0001\n"+
		"\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u0100\b\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u010f\b\u000b\n\u000b"+
		"\f\u000b\u0112\t\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r"+
		"\u0001\r\u0001\r\u0003\r\u011c\b\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f"+
		"\u0135\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0003\u0011\u0148\b\u0011\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012"+
		"\u0153\b\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0003\u0012\u015a\b\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0005\u0014\u017c\b\u0014"+
		"\n\u0014\f\u0014\u017f\t\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0003\u0014\u0187\b\u0014\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0016\u0003\u0016\u0198\b\u0016\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0004\u0017\u01a3\b\u0017\u000b\u0017\f\u0017\u01a4\u0001\u0017"+
		"\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0005\u0019\u01c1\b\u0019\n\u0019\f\u0019\u01c4\t\u0019\u0001"+
		"\u0019\u0001\u0019\u0003\u0019\u01c8\b\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0005\u0019\u01db\b\u0019\n\u0019\f\u0019"+
		"\u01de\t\u0019\u0003\u0019\u01e0\b\u0019\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0003\u001a\u01f1\b\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0003\u001b\u01ff\b\u001b\u0003\u001b\u0201"+
		"\b\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u0212\b\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001"+
		"\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0005"+
		"\u001e\u0220\b\u001e\n\u001e\f\u001e\u0223\t\u001e\u0001\u001e\u0001\u001e"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0003\u001f\u0233\b\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0005\u001f"+
		"\u0238\b\u001f\n\u001f\f\u001f\u023b\t\u001f\u0001\u001f\u0003\u001f\u023e"+
		"\b\u001f\u0001\u001f\u0001\u001f\u0003\u001f\u0242\b\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0001 \u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0003!\u0251\b!\u0001!\u0003!\u0254\b!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0001!\u0003!\u025c\b!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001!\u0001!\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0005\"\u026d\b\"\n\"\f\"\u0270\t\"\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0003#\u0287"+
		"\b#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001"+
		"#\u0003#\u02b1\b#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0005"+
		"#\u02ba\b#\n#\f#\u02bd\t#\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0003$\u02cc\b$\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0003&\u02e7\b&\u0001&\u0001&\u0001&\u0001&\u0003"+
		"&\u02ed\b&\u0001&\u0001&\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0003\'\u02f9\b\'\u0001\'\u0000\u0001F(\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e"+
		" \"$&(*,.02468:<>@BDFHJLN\u0000\u0005\u0001\u000067\u0001\u0000*,\u0001"+
		"\u0000()\u0002\u000012IJ\u0001\u0000/0\u032f\u0000P\u0001\u0000\u0000"+
		"\u0000\u0002_\u0001\u0000\u0000\u0000\u0004m\u0001\u0000\u0000\u0000\u0006"+
		"\u008d\u0001\u0000\u0000\u0000\b\u009d\u0001\u0000\u0000\u0000\n\u00c2"+
		"\u0001\u0000\u0000\u0000\f\u00c4\u0001\u0000\u0000\u0000\u000e\u00d3\u0001"+
		"\u0000\u0000\u0000\u0010\u00d7\u0001\u0000\u0000\u0000\u0012\u00de\u0001"+
		"\u0000\u0000\u0000\u0014\u00ed\u0001\u0000\u0000\u0000\u0016\u0107\u0001"+
		"\u0000\u0000\u0000\u0018\u0113\u0001\u0000\u0000\u0000\u001a\u0118\u0001"+
		"\u0000\u0000\u0000\u001c\u0125\u0001\u0000\u0000\u0000\u001e\u012c\u0001"+
		"\u0000\u0000\u0000 \u0136\u0001\u0000\u0000\u0000\"\u013d\u0001\u0000"+
		"\u0000\u0000$\u014b\u0001\u0000\u0000\u0000&\u015d\u0001\u0000\u0000\u0000"+
		"(\u0166\u0001\u0000\u0000\u0000*\u0188\u0001\u0000\u0000\u0000,\u018f"+
		"\u0001\u0000\u0000\u0000.\u0199\u0001\u0000\u0000\u00000\u01a8\u0001\u0000"+
		"\u0000\u00002\u01b0\u0001\u0000\u0000\u00004\u01f0\u0001\u0000\u0000\u0000"+
		"6\u01f2\u0001\u0000\u0000\u00008\u0205\u0001\u0000\u0000\u0000:\u020a"+
		"\u0001\u0000\u0000\u0000<\u0215\u0001\u0000\u0000\u0000>\u022b\u0001\u0000"+
		"\u0000\u0000@\u0247\u0001\u0000\u0000\u0000B\u024b\u0001\u0000\u0000\u0000"+
		"D\u0265\u0001\u0000\u0000\u0000F\u0286\u0001\u0000\u0000\u0000H\u02cb"+
		"\u0001\u0000\u0000\u0000J\u02cd\u0001\u0000\u0000\u0000L\u02d3\u0001\u0000"+
		"\u0000\u0000N\u02f8\u0001\u0000\u0000\u0000PY\u0006\u0000\uffff\uffff"+
		"\u0000QR\u0003\u0004\u0002\u0000RS\u0006\u0000\uffff\uffff\u0000SX\u0001"+
		"\u0000\u0000\u0000TU\u0003\u0002\u0001\u0000UV\u0006\u0000\uffff\uffff"+
		"\u0000VX\u0001\u0000\u0000\u0000WQ\u0001\u0000\u0000\u0000WT\u0001\u0000"+
		"\u0000\u0000X[\u0001\u0000\u0000\u0000YW\u0001\u0000\u0000\u0000YZ\u0001"+
		"\u0000\u0000\u0000Z\\\u0001\u0000\u0000\u0000[Y\u0001\u0000\u0000\u0000"+
		"\\]\u00030\u0018\u0000]^\u0006\u0000\uffff\uffff\u0000^\u0001\u0001\u0000"+
		"\u0000\u0000_`\u0005\'\u0000\u0000`a\u0005E\u0000\u0000ab\u0006\u0001"+
		"\uffff\uffff\u0000bg\u0005>\u0000\u0000cd\u0003\n\u0005\u0000de\u0006"+
		"\u0001\uffff\uffff\u0000ef\u0005B\u0000\u0000fh\u0001\u0000\u0000\u0000"+
		"gc\u0001\u0000\u0000\u0000hi\u0001\u0000\u0000\u0000ig\u0001\u0000\u0000"+
		"\u0000ij\u0001\u0000\u0000\u0000jk\u0001\u0000\u0000\u0000kl\u0005?\u0000"+
		"\u0000l\u0003\u0001\u0000\u0000\u0000mn\u0005\u0001\u0000\u0000no\u0005"+
		"E\u0000\u0000op\u0006\u0002\uffff\uffff\u0000pv\u0005>\u0000\u0000qr\u0003"+
		"\u0006\u0003\u0000rs\u0006\u0002\uffff\uffff\u0000su\u0001\u0000\u0000"+
		"\u0000tq\u0001\u0000\u0000\u0000ux\u0001\u0000\u0000\u0000vt\u0001\u0000"+
		"\u0000\u0000vw\u0001\u0000\u0000\u0000w|\u0001\u0000\u0000\u0000xv\u0001"+
		"\u0000\u0000\u0000yz\u0003\b\u0004\u0000z{\u0006\u0002\uffff\uffff\u0000"+
		"{}\u0001\u0000\u0000\u0000|y\u0001\u0000\u0000\u0000|}\u0001\u0000\u0000"+
		"\u0000}\u0081\u0001\u0000\u0000\u0000~\u007f\u0003\u0012\t\u0000\u007f"+
		"\u0080\u0006\u0002\uffff\uffff\u0000\u0080\u0082\u0001\u0000\u0000\u0000"+
		"\u0081~\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000\u0082"+
		"\u0088\u0001\u0000\u0000\u0000\u0083\u0084\u0003\u0014\n\u0000\u0084\u0085"+
		"\u0006\u0002\uffff\uffff\u0000\u0085\u0087\u0001\u0000\u0000\u0000\u0086"+
		"\u0083\u0001\u0000\u0000\u0000\u0087\u008a\u0001\u0000\u0000\u0000\u0088"+
		"\u0086\u0001\u0000\u0000\u0000\u0088\u0089\u0001\u0000\u0000\u0000\u0089"+
		"\u008b\u0001\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000\u008b"+
		"\u008c\u0005?\u0000\u0000\u008c\u0005\u0001\u0000\u0000\u0000\u008d\u008e"+
		"\u0005%\u0000\u0000\u008e\u008f\u0005E\u0000\u0000\u008f\u0090\u0006\u0003"+
		"\uffff\uffff\u0000\u0090\u0096\u0005>\u0000\u0000\u0091\u0092\u0005E\u0000"+
		"\u0000\u0092\u0093\u0006\u0003\uffff\uffff\u0000\u0093\u0095\u0005@\u0000"+
		"\u0000\u0094\u0091\u0001\u0000\u0000\u0000\u0095\u0098\u0001\u0000\u0000"+
		"\u0000\u0096\u0094\u0001\u0000\u0000\u0000\u0096\u0097\u0001\u0000\u0000"+
		"\u0000\u0097\u0099\u0001\u0000\u0000\u0000\u0098\u0096\u0001\u0000\u0000"+
		"\u0000\u0099\u009a\u0005E\u0000\u0000\u009a\u009b\u0006\u0003\uffff\uffff"+
		"\u0000\u009b\u009c\u0005?\u0000\u0000\u009c\u0007\u0001\u0000\u0000\u0000"+
		"\u009d\u009e\u0006\u0004\uffff\uffff\u0000\u009e\u009f\u0005\u001c\u0000"+
		"\u0000\u009f\u00ad\u0005>\u0000\u0000\u00a0\u00a1\u0003\n\u0005\u0000"+
		"\u00a1\u00a7\u0006\u0004\uffff\uffff\u0000\u00a2\u00a3\u0005:\u0000\u0000"+
		"\u00a3\u00a4\u0003\u001a\r\u0000\u00a4\u00a5\u0006\u0004\uffff\uffff\u0000"+
		"\u00a5\u00a6\u0005;\u0000\u0000\u00a6\u00a8\u0001\u0000\u0000\u0000\u00a7"+
		"\u00a2\u0001\u0000\u0000\u0000\u00a7\u00a8\u0001\u0000\u0000\u0000\u00a8"+
		"\u00a9\u0001\u0000\u0000\u0000\u00a9\u00aa\u0005B\u0000\u0000\u00aa\u00ac"+
		"\u0001\u0000\u0000\u0000\u00ab\u00a0\u0001\u0000\u0000\u0000\u00ac\u00af"+
		"\u0001\u0000\u0000\u0000\u00ad\u00ab\u0001\u0000\u0000\u0000\u00ad\u00ae"+
		"\u0001\u0000\u0000\u0000\u00ae\u00b0\u0001\u0000\u0000\u0000\u00af\u00ad"+
		"\u0001\u0000\u0000\u0000\u00b0\u00b1\u0005?\u0000\u0000\u00b1\t\u0001"+
		"\u0000\u0000\u0000\u00b2\u00b3\u0003\u000e\u0007\u0000\u00b3\u00b4\u0005"+
		"E\u0000\u0000\u00b4\u00b8\u0006\u0005\uffff\uffff\u0000\u00b5\u00b6\u0003"+
		"\f\u0006\u0000\u00b6\u00b7\u0006\u0005\uffff\uffff\u0000\u00b7\u00b9\u0001"+
		"\u0000\u0000\u0000\u00b8\u00b5\u0001\u0000\u0000\u0000\u00b8\u00b9\u0001"+
		"\u0000\u0000\u0000\u00b9\u00c3\u0001\u0000\u0000\u0000\u00ba\u00bb\u0003"+
		"\u0018\f\u0000\u00bb\u00bc\u0005E\u0000\u0000\u00bc\u00bd\u0006\u0005"+
		"\uffff\uffff\u0000\u00bd\u00c3\u0001\u0000\u0000\u0000\u00be\u00bf\u0003"+
		"\u0010\b\u0000\u00bf\u00c0\u0005E\u0000\u0000\u00c0\u00c1\u0006\u0005"+
		"\uffff\uffff\u0000\u00c1\u00c3\u0001\u0000\u0000\u0000\u00c2\u00b2\u0001"+
		"\u0000\u0000\u0000\u00c2\u00ba\u0001\u0000\u0000\u0000\u00c2\u00be\u0001"+
		"\u0000\u0000\u0000\u00c3\u000b\u0001\u0000\u0000\u0000\u00c4\u00c5\u0005"+
		"<\u0000\u0000\u00c5\u00c6\u0005D\u0000\u0000\u00c6\u00c7\u0006\u0006\uffff"+
		"\uffff\u0000\u00c7\u00c8\u0005=\u0000\u0000\u00c8\r\u0001\u0000\u0000"+
		"\u0000\u00c9\u00ca\u0005\u0002\u0000\u0000\u00ca\u00d4\u0006\u0007\uffff"+
		"\uffff\u0000\u00cb\u00cc\u0005\u0004\u0000\u0000\u00cc\u00d4\u0006\u0007"+
		"\uffff\uffff\u0000\u00cd\u00ce\u0005\u000f\u0000\u0000\u00ce\u00d4\u0006"+
		"\u0007\uffff\uffff\u0000\u00cf\u00d0\u0005$\u0000\u0000\u00d0\u00d4\u0006"+
		"\u0007\uffff\uffff\u0000\u00d1\u00d2\u0005E\u0000\u0000\u00d2\u00d4\u0006"+
		"\u0007\uffff\uffff\u0000\u00d3\u00c9\u0001\u0000\u0000\u0000\u00d3\u00cb"+
		"\u0001\u0000\u0000\u0000\u00d3\u00cd\u0001\u0000\u0000\u0000\u00d3\u00cf"+
		"\u0001\u0000\u0000\u0000\u00d3\u00d1\u0001\u0000\u0000\u0000\u00d4\u000f"+
		"\u0001\u0000\u0000\u0000\u00d5\u00d8\u0005\u001a\u0000\u0000\u00d6\u00d8"+
		"\u0005\u001b\u0000\u0000\u00d7\u00d5\u0001\u0000\u0000\u0000\u00d7\u00d6"+
		"\u0001\u0000\u0000\u0000\u00d8\u00d9\u0001\u0000\u0000\u0000\u00d9\u00da"+
		"\u00052\u0000\u0000\u00da\u00db\u0003\u000e\u0007\u0000\u00db\u00dc\u0006"+
		"\b\uffff\uffff\u0000\u00dc\u00dd\u00051\u0000\u0000\u00dd\u0011\u0001"+
		"\u0000\u0000\u0000\u00de\u00df\u0006\t\uffff\uffff\u0000\u00df\u00e0\u0005"+
		"E\u0000\u0000\u00e0\u00e1\u0006\t\uffff\uffff\u0000\u00e1\u00e5\u0005"+
		":\u0000\u0000\u00e2\u00e3\u0003\u0016\u000b\u0000\u00e3\u00e4\u0006\t"+
		"\uffff\uffff\u0000\u00e4\u00e6\u0001\u0000\u0000\u0000\u00e5\u00e2\u0001"+
		"\u0000\u0000\u0000\u00e5\u00e6\u0001\u0000\u0000\u0000\u00e6\u00e7\u0001"+
		"\u0000\u0000\u0000\u00e7\u00e8\u0005;\u0000\u0000\u00e8\u00e9\u0005>\u0000"+
		"\u0000\u00e9\u00ea\u00032\u0019\u0000\u00ea\u00eb\u0006\t\uffff\uffff"+
		"\u0000\u00eb\u00ec\u0005?\u0000\u0000\u00ec\u0013\u0001\u0000\u0000\u0000"+
		"\u00ed\u00f2\u0006\n\uffff\uffff\u0000\u00ee\u00ef\u0005\u0006\u0000\u0000"+
		"\u00ef\u00f3\u0006\n\uffff\uffff\u0000\u00f0\u00f1\u0005\f\u0000\u0000"+
		"\u00f1\u00f3\u0006\n\uffff\uffff\u0000\u00f2\u00ee\u0001\u0000\u0000\u0000"+
		"\u00f2\u00f0\u0001\u0000\u0000\u0000\u00f3\u00f7\u0001\u0000\u0000\u0000"+
		"\u00f4\u00f5\u0003\u001c\u000e\u0000\u00f5\u00f6\u0006\n\uffff\uffff\u0000"+
		"\u00f6\u00f8\u0001\u0000\u0000\u0000\u00f7\u00f4\u0001\u0000\u0000\u0000"+
		"\u00f7\u00f8\u0001\u0000\u0000\u0000\u00f8\u00f9\u0001\u0000\u0000\u0000"+
		"\u00f9\u00fa\u0005E\u0000\u0000\u00fa\u00fb\u0006\n\uffff\uffff\u0000"+
		"\u00fb\u00ff\u0005:\u0000\u0000\u00fc\u00fd\u0003\u0016\u000b\u0000\u00fd"+
		"\u00fe\u0006\n\uffff\uffff\u0000\u00fe\u0100\u0001\u0000\u0000\u0000\u00ff"+
		"\u00fc\u0001\u0000\u0000\u0000\u00ff\u0100\u0001\u0000\u0000\u0000\u0100"+
		"\u0101\u0001\u0000\u0000\u0000\u0101\u0102\u0005;\u0000\u0000\u0102\u0103"+
		"\u0005>\u0000\u0000\u0103\u0104\u00032\u0019\u0000\u0104\u0105\u0006\n"+
		"\uffff\uffff\u0000\u0105\u0106\u0005?\u0000\u0000\u0106\u0015\u0001\u0000"+
		"\u0000\u0000\u0107\u0108\u0006\u000b\uffff\uffff\u0000\u0108\u0109\u0003"+
		"\n\u0005\u0000\u0109\u0110\u0006\u000b\uffff\uffff\u0000\u010a\u010b\u0005"+
		"@\u0000\u0000\u010b\u010c\u0003\n\u0005\u0000\u010c\u010d\u0006\u000b"+
		"\uffff\uffff\u0000\u010d\u010f\u0001\u0000\u0000\u0000\u010e\u010a\u0001"+
		"\u0000\u0000\u0000\u010f\u0112\u0001\u0000\u0000\u0000\u0110\u010e\u0001"+
		"\u0000\u0000\u0000\u0110\u0111\u0001\u0000\u0000\u0000\u0111\u0017\u0001"+
		"\u0000\u0000\u0000\u0112\u0110\u0001\u0000\u0000\u0000\u0113\u0114\u0003"+
		"\u000e\u0007\u0000\u0114\u0115\u0006\f\uffff\uffff\u0000\u0115\u0116\u0005"+
		"<\u0000\u0000\u0116\u0117\u0005=\u0000\u0000\u0117\u0019\u0001\u0000\u0000"+
		"\u0000\u0118\u011b\u0006\r\uffff\uffff\u0000\u0119\u011c\u0005\r\u0000"+
		"\u0000\u011a\u011c\u0005\u0016\u0000\u0000\u011b\u0119\u0001\u0000\u0000"+
		"\u0000\u011b\u011a\u0001\u0000\u0000\u0000\u011c\u011d\u0001\u0000\u0000"+
		"\u0000\u011d\u011e\u0005:\u0000\u0000\u011e\u011f\u0003\u001e\u000f\u0000"+
		"\u011f\u0120\u0006\r\uffff\uffff\u0000\u0120\u0121\u0005@\u0000\u0000"+
		"\u0121\u0122\u0003\u001e\u000f\u0000\u0122\u0123\u0006\r\uffff\uffff\u0000"+
		"\u0123\u0124\u0005;\u0000\u0000\u0124\u001b\u0001\u0000\u0000\u0000\u0125"+
		"\u0126\u0006\u000e\uffff\uffff\u0000\u0126\u0127\u0005\u0012\u0000\u0000"+
		"\u0127\u0128\u0005:\u0000\u0000\u0128\u0129\u0003\u001a\r\u0000\u0129"+
		"\u012a\u0006\u000e\uffff\uffff\u0000\u012a\u012b\u0005;\u0000\u0000\u012b"+
		"\u001d\u0001\u0000\u0000\u0000\u012c\u0134\u0006\u000f\uffff\uffff\u0000"+
		"\u012d\u012e\u0005E\u0000\u0000\u012e\u0135\u0006\u000f\uffff\uffff\u0000"+
		"\u012f\u0135\u0005\u0014\u0000\u0000\u0130\u0135\u0005\u0007\u0000\u0000"+
		"\u0131\u0132\u0003\u001a\r\u0000\u0132\u0133\u0006\u000f\uffff\uffff\u0000"+
		"\u0133\u0135\u0001\u0000\u0000\u0000\u0134\u012d\u0001\u0000\u0000\u0000"+
		"\u0134\u012f\u0001\u0000\u0000\u0000\u0134\u0130\u0001\u0000\u0000\u0000"+
		"\u0134\u0131\u0001\u0000\u0000\u0000\u0135\u001f\u0001\u0000\u0000\u0000"+
		"\u0136\u0137\u0005\u000b\u0000\u0000\u0137\u0138\u0003\"\u0011\u0000\u0138"+
		"\u0139\u0005>\u0000\u0000\u0139\u013a\u00032\u0019\u0000\u013a\u013b\u0006"+
		"\u0010\uffff\uffff\u0000\u013b\u013c\u0005?\u0000\u0000\u013c!\u0001\u0000"+
		"\u0000\u0000\u013d\u013e\u0006\u0011\uffff\uffff\u0000\u013e\u013f\u0005"+
		":\u0000\u0000\u013f\u0140\u0005E\u0000\u0000\u0140\u0141\u0006\u0011\uffff"+
		"\uffff\u0000\u0141\u0147\u0005&\u0000\u0000\u0142\u0143\u0005E\u0000\u0000"+
		"\u0143\u0148\u0006\u0011\uffff\uffff\u0000\u0144\u0145\u0003$\u0012\u0000"+
		"\u0145\u0146\u0006\u0011\uffff\uffff\u0000\u0146\u0148\u0001\u0000\u0000"+
		"\u0000\u0147\u0142\u0001\u0000\u0000\u0000\u0147\u0144\u0001\u0000\u0000"+
		"\u0000\u0148\u0149\u0001\u0000\u0000\u0000\u0149\u014a\u0005;\u0000\u0000"+
		"\u014a#\u0001\u0000\u0000\u0000\u014b\u014c\u0006\u0012\uffff\uffff\u0000"+
		"\u014c\u014d\u0005\u0013\u0000\u0000\u014d\u0152\u0005:\u0000\u0000\u014e"+
		"\u014f\u0005E\u0000\u0000\u014f\u0153\u0006\u0012\uffff\uffff\u0000\u0150"+
		"\u0151\u0005D\u0000\u0000\u0151\u0153\u0006\u0012\uffff\uffff\u0000\u0152"+
		"\u014e\u0001\u0000\u0000\u0000\u0152\u0150\u0001\u0000\u0000\u0000\u0153"+
		"\u0154\u0001\u0000\u0000\u0000\u0154\u0159\u0005@\u0000\u0000\u0155\u0156"+
		"\u0005E\u0000\u0000\u0156\u015a\u0006\u0012\uffff\uffff\u0000\u0157\u0158"+
		"\u0005D\u0000\u0000\u0158\u015a\u0006\u0012\uffff\uffff\u0000\u0159\u0155"+
		"\u0001\u0000\u0000\u0000\u0159\u0157\u0001\u0000\u0000\u0000\u015a\u015b"+
		"\u0001\u0000\u0000\u0000\u015b\u015c\u0005;\u0000\u0000\u015c%\u0001\u0000"+
		"\u0000\u0000\u015d\u015e\u0005\u0011\u0000\u0000\u015e\u015f\u0005:\u0000"+
		"\u0000\u015f\u0160\u0003F#\u0000\u0160\u0161\u0005;\u0000\u0000\u0161"+
		"\u0162\u0005>\u0000\u0000\u0162\u0163\u00032\u0019\u0000\u0163\u0164\u0006"+
		"\u0013\uffff\uffff\u0000\u0164\u0165\u0005?\u0000\u0000\u0165\'\u0001"+
		"\u0000\u0000\u0000\u0166\u0167\u0005\u0003\u0000\u0000\u0167\u0168\u0006"+
		"\u0014\uffff\uffff\u0000\u0168\u0169\u0005:\u0000\u0000\u0169\u016a\u0003"+
		"F#\u0000\u016a\u016b\u0006\u0014\uffff\uffff\u0000\u016b\u016c\u0005;"+
		"\u0000\u0000\u016c\u016d\u0005>\u0000\u0000\u016d\u016e\u00032\u0019\u0000"+
		"\u016e\u016f\u0006\u0014\uffff\uffff\u0000\u016f\u017d\u0005?\u0000\u0000"+
		"\u0170\u0171\u0005\t\u0000\u0000\u0171\u0172\u0005\u0003\u0000\u0000\u0172"+
		"\u0173\u0005:\u0000\u0000\u0173\u0174\u0003F#\u0000\u0174\u0175\u0006"+
		"\u0014\uffff\uffff\u0000\u0175\u0176\u0005;\u0000\u0000\u0176\u0177\u0005"+
		">\u0000\u0000\u0177\u0178\u00032\u0019\u0000\u0178\u0179\u0006\u0014\uffff"+
		"\uffff\u0000\u0179\u017a\u0005?\u0000\u0000\u017a\u017c\u0001\u0000\u0000"+
		"\u0000\u017b\u0170\u0001\u0000\u0000\u0000\u017c\u017f\u0001\u0000\u0000"+
		"\u0000\u017d\u017b\u0001\u0000\u0000\u0000\u017d\u017e\u0001\u0000\u0000"+
		"\u0000\u017e\u0186\u0001\u0000\u0000\u0000\u017f\u017d\u0001\u0000\u0000"+
		"\u0000\u0180\u0181\u0005\t\u0000\u0000\u0181\u0182\u0005>\u0000\u0000"+
		"\u0182\u0183\u00032\u0019\u0000\u0183\u0184\u0006\u0014\uffff\uffff\u0000"+
		"\u0184\u0185\u0005?\u0000\u0000\u0185\u0187\u0001\u0000\u0000\u0000\u0186"+
		"\u0180\u0001\u0000\u0000\u0000\u0186\u0187\u0001\u0000\u0000\u0000\u0187"+
		")\u0001\u0000\u0000\u0000\u0188\u0189\u0005\u0015\u0000\u0000\u0189\u018a"+
		"\u0006\u0015\uffff\uffff\u0000\u018a\u018b\u0005>\u0000\u0000\u018b\u018c"+
		"\u0003,\u0016\u0000\u018c\u018d\u0006\u0015\uffff\uffff\u0000\u018d\u018e"+
		"\u0005?\u0000\u0000\u018e+\u0001\u0000\u0000\u0000\u018f\u0190\u0006\u0016"+
		"\uffff\uffff\u0000\u0190\u0191\u00032\u0019\u0000\u0191\u0197\u0006\u0016"+
		"\uffff\uffff\u0000\u0192\u0193\u0003.\u0017\u0000\u0193\u0194\u0006\u0016"+
		"\uffff\uffff\u0000\u0194\u0195\u00032\u0019\u0000\u0195\u0196\u0006\u0016"+
		"\uffff\uffff\u0000\u0196\u0198\u0001\u0000\u0000\u0000\u0197\u0192\u0001"+
		"\u0000\u0000\u0000\u0197\u0198\u0001\u0000\u0000\u0000\u0198-\u0001\u0000"+
		"\u0000\u0000\u0199\u019a\u0003F#\u0000\u019a\u019b\u0006\u0017\uffff\uffff"+
		"\u0000\u019b\u019c\u00059\u0000\u0000\u019c\u019d\u0003F#\u0000\u019d"+
		"\u01a2\u0006\u0017\uffff\uffff\u0000\u019e\u019f\u0005.\u0000\u0000\u019f"+
		"\u01a0\u0003F#\u0000\u01a0\u01a1\u0006\u0017\uffff\uffff\u0000\u01a1\u01a3"+
		"\u0001\u0000\u0000\u0000\u01a2\u019e\u0001\u0000\u0000\u0000\u01a3\u01a4"+
		"\u0001\u0000\u0000\u0000\u01a4\u01a2\u0001\u0000\u0000\u0000\u01a4\u01a5"+
		"\u0001\u0000\u0000\u0000\u01a5\u01a6\u0001\u0000\u0000\u0000\u01a6\u01a7"+
		"\u0005B\u0000\u0000\u01a7/\u0001\u0000\u0000\u0000\u01a8\u01a9\u0005 "+
		"\u0000\u0000\u01a9\u01aa\u0005:\u0000\u0000\u01aa\u01ab\u0005;\u0000\u0000"+
		"\u01ab\u01ac\u0005>\u0000\u0000\u01ac\u01ad\u00032\u0019\u0000\u01ad\u01ae"+
		"\u0006\u0018\uffff\uffff\u0000\u01ae\u01af\u0005?\u0000\u0000\u01af1\u0001"+
		"\u0000\u0000\u0000\u01b0\u01c2\u0006\u0019\uffff\uffff\u0000\u01b1\u01b2"+
		"\u0003 \u0010\u0000\u01b2\u01b3\u0006\u0019\uffff\uffff\u0000\u01b3\u01c1"+
		"\u0001\u0000\u0000\u0000\u01b4\u01b5\u0003&\u0013\u0000\u01b5\u01b6\u0006"+
		"\u0019\uffff\uffff\u0000\u01b6\u01c1\u0001\u0000\u0000\u0000\u01b7\u01b8"+
		"\u0003(\u0014\u0000\u01b8\u01b9\u0006\u0019\uffff\uffff\u0000\u01b9\u01c1"+
		"\u0001\u0000\u0000\u0000\u01ba\u01bb\u0003*\u0015\u0000\u01bb\u01bc\u0006"+
		"\u0019\uffff\uffff\u0000\u01bc\u01c1\u0001\u0000\u0000\u0000\u01bd\u01be"+
		"\u00034\u001a\u0000\u01be\u01bf\u0006\u0019\uffff\uffff\u0000\u01bf\u01c1"+
		"\u0001\u0000\u0000\u0000\u01c0\u01b1\u0001\u0000\u0000\u0000\u01c0\u01b4"+
		"\u0001\u0000\u0000\u0000\u01c0\u01b7\u0001\u0000\u0000\u0000\u01c0\u01ba"+
		"\u0001\u0000\u0000\u0000\u01c0\u01bd\u0001\u0000\u0000\u0000\u01c1\u01c4"+
		"\u0001\u0000\u0000\u0000\u01c2\u01c0\u0001\u0000\u0000\u0000\u01c2\u01c3"+
		"\u0001\u0000\u0000\u0000\u01c3\u01df\u0001\u0000\u0000\u0000\u01c4\u01c2"+
		"\u0001\u0000\u0000\u0000\u01c5\u01c8\u0005\u0010\u0000\u0000\u01c6\u01c8"+
		"\u0005\n\u0000\u0000\u01c7\u01c5\u0001\u0000\u0000\u0000\u01c7\u01c6\u0001"+
		"\u0000\u0000\u0000\u01c8\u01c9\u0001\u0000\u0000\u0000\u01c9\u01ca\u0005"+
		"B\u0000\u0000\u01ca\u01dc\u0001\u0000\u0000\u0000\u01cb\u01cc\u0003 \u0010"+
		"\u0000\u01cc\u01cd\u0006\u0019\uffff\uffff\u0000\u01cd\u01db\u0001\u0000"+
		"\u0000\u0000\u01ce\u01cf\u0003&\u0013\u0000\u01cf\u01d0\u0006\u0019\uffff"+
		"\uffff\u0000\u01d0\u01db\u0001\u0000\u0000\u0000\u01d1\u01d2\u0003(\u0014"+
		"\u0000\u01d2\u01d3\u0006\u0019\uffff\uffff\u0000\u01d3\u01db\u0001\u0000"+
		"\u0000\u0000\u01d4\u01d5\u0003*\u0015\u0000\u01d5\u01d6\u0006\u0019\uffff"+
		"\uffff\u0000\u01d6\u01db\u0001\u0000\u0000\u0000\u01d7\u01d8\u00034\u001a"+
		"\u0000\u01d8\u01d9\u0006\u0019\uffff\uffff\u0000\u01d9\u01db\u0001\u0000"+
		"\u0000\u0000\u01da\u01cb\u0001\u0000\u0000\u0000\u01da\u01ce\u0001\u0000"+
		"\u0000\u0000\u01da\u01d1\u0001\u0000\u0000\u0000\u01da\u01d4\u0001\u0000"+
		"\u0000\u0000\u01da\u01d7\u0001\u0000\u0000\u0000\u01db\u01de\u0001\u0000"+
		"\u0000\u0000\u01dc\u01da\u0001\u0000\u0000\u0000\u01dc\u01dd\u0001\u0000"+
		"\u0000\u0000\u01dd\u01e0\u0001\u0000\u0000\u0000\u01de\u01dc\u0001\u0000"+
		"\u0000\u0000\u01df\u01c7\u0001\u0000\u0000\u0000\u01df\u01e0\u0001\u0000"+
		"\u0000\u0000\u01e03\u0001\u0000\u0000\u0000\u01e1\u01e2\u00036\u001b\u0000"+
		"\u01e2\u01e3\u0006\u001a\uffff\uffff\u0000\u01e3\u01f1\u0001\u0000\u0000"+
		"\u0000\u01e4\u01e5\u0003>\u001f\u0000\u01e5\u01e6\u0006\u001a\uffff\uffff"+
		"\u0000\u01e6\u01f1\u0001\u0000\u0000\u0000\u01e7\u01e8\u0003@ \u0000\u01e8"+
		"\u01e9\u0006\u001a\uffff\uffff\u0000\u01e9\u01f1\u0001\u0000\u0000\u0000"+
		"\u01ea\u01eb\u0003B!\u0000\u01eb\u01ec\u0006\u001a\uffff\uffff\u0000\u01ec"+
		"\u01f1\u0001\u0000\u0000\u0000\u01ed\u01ee\u00038\u001c\u0000\u01ee\u01ef"+
		"\u0006\u001a\uffff\uffff\u0000\u01ef\u01f1\u0001\u0000\u0000\u0000\u01f0"+
		"\u01e1\u0001\u0000\u0000\u0000\u01f0\u01e4\u0001\u0000\u0000\u0000\u01f0"+
		"\u01e7\u0001\u0000\u0000\u0000\u01f0\u01ea\u0001\u0000\u0000\u0000\u01f0"+
		"\u01ed\u0001\u0000\u0000\u0000\u01f15\u0001\u0000\u0000\u0000\u01f2\u01f3"+
		"\u0006\u001b\uffff\uffff\u0000\u01f3\u0200\u0003\n\u0005\u0000\u01f4\u01fe"+
		"\u00059\u0000\u0000\u01f5\u01f6\u0003:\u001d\u0000\u01f6\u01f7\u0006\u001b"+
		"\uffff\uffff\u0000\u01f7\u01ff\u0001\u0000\u0000\u0000\u01f8\u01f9\u0003"+
		"<\u001e\u0000\u01f9\u01fa\u0006\u001b\uffff\uffff\u0000\u01fa\u01ff\u0001"+
		"\u0000\u0000\u0000\u01fb\u01fc\u0003F#\u0000\u01fc\u01fd\u0006\u001b\uffff"+
		"\uffff\u0000\u01fd\u01ff\u0001\u0000\u0000\u0000\u01fe\u01f5\u0001\u0000"+
		"\u0000\u0000\u01fe\u01f8\u0001\u0000\u0000\u0000\u01fe\u01fb\u0001\u0000"+
		"\u0000\u0000\u01ff\u0201\u0001\u0000\u0000\u0000\u0200\u01f4\u0001\u0000"+
		"\u0000\u0000\u0200\u0201\u0001\u0000\u0000\u0000\u0201\u0202\u0001\u0000"+
		"\u0000\u0000\u0202\u0203\u0006\u001b\uffff\uffff\u0000\u0203\u0204\u0005"+
		"B\u0000\u0000\u02047\u0001\u0000\u0000\u0000\u0205\u0206\u0005-\u0000"+
		"\u0000\u0206\u0207\u0003F#\u0000\u0207\u0208\u0005B\u0000\u0000\u0208"+
		"\u0209\u0006\u001c\uffff\uffff\u0000\u02099\u0001\u0000\u0000\u0000\u020a"+
		"\u020b\u0005#\u0000\u0000\u020b\u020c\u0005E\u0000\u0000\u020c\u020d\u0006"+
		"\u001d\uffff\uffff\u0000\u020d\u0211\u0005:\u0000\u0000\u020e\u020f\u0003"+
		"F#\u0000\u020f\u0210\u0006\u001d\uffff\uffff\u0000\u0210\u0212\u0001\u0000"+
		"\u0000\u0000\u0211\u020e\u0001\u0000\u0000\u0000\u0211\u0212\u0001\u0000"+
		"\u0000\u0000\u0212\u0213\u0001\u0000\u0000\u0000\u0213\u0214\u0005;\u0000"+
		"\u0000\u0214;\u0001\u0000\u0000\u0000\u0215\u0216\u0005E\u0000\u0000\u0216"+
		"\u0217\u0006\u001e\uffff\uffff\u0000\u0217\u0221\u0005>\u0000\u0000\u0218"+
		"\u0219\u0005E\u0000\u0000\u0219\u021a\u0006\u001e\uffff\uffff\u0000\u021a"+
		"\u021b\u0005C\u0000\u0000\u021b\u021c\u0003F#\u0000\u021c\u021d\u0006"+
		"\u001e\uffff\uffff\u0000\u021d\u021e\u0005@\u0000\u0000\u021e\u0220\u0001"+
		"\u0000\u0000\u0000\u021f\u0218\u0001\u0000\u0000\u0000\u0220\u0223\u0001"+
		"\u0000\u0000\u0000\u0221\u021f\u0001\u0000\u0000\u0000\u0221\u0222\u0001"+
		"\u0000\u0000\u0000\u0222\u0224\u0001\u0000\u0000\u0000\u0223\u0221\u0001"+
		"\u0000\u0000\u0000\u0224\u0225\u0005E\u0000\u0000\u0225\u0226\u0006\u001e"+
		"\uffff\uffff\u0000\u0226\u0227\u0005C\u0000\u0000\u0227\u0228\u0003F#"+
		"\u0000\u0228\u0229\u0006\u001e\uffff\uffff\u0000\u0229\u022a\u0005?\u0000"+
		"\u0000\u022a=\u0001\u0000\u0000\u0000\u022b\u0232\u0006\u001f\uffff\uffff"+
		"\u0000\u022c\u022d\u0005E\u0000\u0000\u022d\u0233\u0006\u001f\uffff\uffff"+
		"\u0000\u022e\u022f\u0005\u0007\u0000\u0000\u022f\u0230\u0005A\u0000\u0000"+
		"\u0230\u0231\u0005E\u0000\u0000\u0231\u0233\u0006\u001f\uffff\uffff\u0000"+
		"\u0232\u022c\u0001\u0000\u0000\u0000\u0232\u022e\u0001\u0000\u0000\u0000"+
		"\u0233\u0239\u0001\u0000\u0000\u0000\u0234\u0235\u0005A\u0000\u0000\u0235"+
		"\u0236\u0005E\u0000\u0000\u0236\u0238\u0006\u001f\uffff\uffff\u0000\u0237"+
		"\u0234\u0001\u0000\u0000\u0000\u0238\u023b\u0001\u0000\u0000\u0000\u0239"+
		"\u0237\u0001\u0000\u0000\u0000\u0239\u023a\u0001\u0000\u0000\u0000\u023a"+
		"\u023d\u0001\u0000\u0000\u0000\u023b\u0239\u0001\u0000\u0000\u0000\u023c"+
		"\u023e\u0003\f\u0006\u0000\u023d\u023c\u0001\u0000\u0000\u0000\u023d\u023e"+
		"\u0001\u0000\u0000\u0000\u023e\u023f\u0001\u0000\u0000\u0000\u023f\u0241"+
		"\u00059\u0000\u0000\u0240\u0242\u0005#\u0000\u0000\u0241\u0240\u0001\u0000"+
		"\u0000\u0000\u0241\u0242\u0001\u0000\u0000\u0000\u0242\u0243\u0001\u0000"+
		"\u0000\u0000\u0243\u0244\u0003F#\u0000\u0244\u0245\u0006\u001f\uffff\uffff"+
		"\u0000\u0245\u0246\u0005B\u0000\u0000\u0246?\u0001\u0000\u0000\u0000\u0247"+
		"\u0248\u0003F#\u0000\u0248\u0249\u0006 \uffff\uffff\u0000\u0249\u024a"+
		"\u0005B\u0000\u0000\u024aA\u0001\u0000\u0000\u0000\u024b\u0253\u0006!"+
		"\uffff\uffff\u0000\u024c\u024d\u0005E\u0000\u0000\u024d\u0251\u0006!\uffff"+
		"\uffff\u0000\u024e\u024f\u0005\u0007\u0000\u0000\u024f\u0251\u0006!\uffff"+
		"\uffff\u0000\u0250\u024c\u0001\u0000\u0000\u0000\u0250\u024e\u0001\u0000"+
		"\u0000\u0000\u0251\u0252\u0001\u0000\u0000\u0000\u0252\u0254\u0005A\u0000"+
		"\u0000\u0253\u0250\u0001\u0000\u0000\u0000\u0253\u0254\u0001\u0000\u0000"+
		"\u0000\u0254\u0255\u0001\u0000\u0000\u0000\u0255\u0256\u0005E\u0000\u0000"+
		"\u0256\u0257\u0006!\uffff\uffff\u0000\u0257\u025b\u0005:\u0000\u0000\u0258"+
		"\u0259\u0003F#\u0000\u0259\u025a\u0006!\uffff\uffff\u0000\u025a\u025c"+
		"\u0001\u0000\u0000\u0000\u025b\u0258\u0001\u0000\u0000\u0000\u025b\u025c"+
		"\u0001\u0000\u0000\u0000\u025c\u025d\u0001\u0000\u0000\u0000\u025d\u025e"+
		"\u0005;\u0000\u0000\u025e\u025f\u0005\u0005\u0000\u0000\u025f\u0260\u0005"+
		":\u0000\u0000\u0260\u0261\u0003\u001a\r\u0000\u0261\u0262\u0006!\uffff"+
		"\uffff\u0000\u0262\u0263\u0005;\u0000\u0000\u0263\u0264\u0005B\u0000\u0000"+
		"\u0264C\u0001\u0000\u0000\u0000\u0265\u0266\u0006\"\uffff\uffff\u0000"+
		"\u0266\u0267\u0003F#\u0000\u0267\u026e\u0006\"\uffff\uffff\u0000\u0268"+
		"\u0269\u0005@\u0000\u0000\u0269\u026a\u0003F#\u0000\u026a\u026b\u0006"+
		"\"\uffff\uffff\u0000\u026b\u026d\u0001\u0000\u0000\u0000\u026c\u0268\u0001"+
		"\u0000\u0000\u0000\u026d\u0270\u0001\u0000\u0000\u0000\u026e\u026c\u0001"+
		"\u0000\u0000\u0000\u026e\u026f\u0001\u0000\u0000\u0000\u026fE\u0001\u0000"+
		"\u0000\u0000\u0270\u026e\u0001\u0000\u0000\u0000\u0271\u0272\u0006#\uffff"+
		"\uffff\u0000\u0272\u0273\u0005:\u0000\u0000\u0273\u0274\u0003F#\u0000"+
		"\u0274\u0275\u0005;\u0000\u0000\u0275\u0276\u0006#\uffff\uffff\u0000\u0276"+
		"\u0287\u0001\u0000\u0000\u0000\u0277\u0278\u0007\u0000\u0000\u0000\u0278"+
		"\u0279\u0003F#\n\u0279\u027a\u0006#\uffff\uffff\u0000\u027a\u0287\u0001"+
		"\u0000\u0000\u0000\u027b\u027c\u0005)\u0000\u0000\u027c\u027d\u0003F#"+
		"\t\u027d\u027e\u0006#\uffff\uffff\u0000\u027e\u0287\u0001\u0000\u0000"+
		"\u0000\u027f\u0280\u00055\u0000\u0000\u0280\u0281\u0003F#\b\u0281\u0282"+
		"\u0006#\uffff\uffff\u0000\u0282\u0287\u0001\u0000\u0000\u0000\u0283\u0284"+
		"\u0003H$\u0000\u0284\u0285\u0006#\uffff\uffff\u0000\u0285\u0287\u0001"+
		"\u0000\u0000\u0000\u0286\u0271\u0001\u0000\u0000\u0000\u0286\u0277\u0001"+
		"\u0000\u0000\u0000\u0286\u027b\u0001\u0000\u0000\u0000\u0286\u027f\u0001"+
		"\u0000\u0000\u0000\u0286\u0283\u0001\u0000\u0000\u0000\u0287\u02bb\u0001"+
		"\u0000\u0000\u0000\u0288\u0289\n\f\u0000\u0000\u0289\u028a\u0005A\u0000"+
		"\u0000\u028a\u028b\u0003F#\r\u028b\u028c\u0006#\uffff\uffff\u0000\u028c"+
		"\u02ba\u0001\u0000\u0000\u0000\u028d\u028e\n\u0007\u0000\u0000\u028e\u028f"+
		"\u0007\u0001\u0000\u0000\u028f\u0290\u0003F#\b\u0290\u0291\u0006#\uffff"+
		"\uffff\u0000\u0291\u02ba\u0001\u0000\u0000\u0000\u0292\u0293\n\u0006\u0000"+
		"\u0000\u0293\u0294\u0007\u0002\u0000\u0000\u0294\u0295\u0003F#\u0007\u0295"+
		"\u0296\u0006#\uffff\uffff\u0000\u0296\u02ba\u0001\u0000\u0000\u0000\u0297"+
		"\u0298\n\u0005\u0000\u0000\u0298\u0299\u0007\u0003\u0000\u0000\u0299\u029a"+
		"\u0003F#\u0006\u029a\u029b\u0006#\uffff\uffff\u0000\u029b\u02ba\u0001"+
		"\u0000\u0000\u0000\u029c\u029d\n\u0004\u0000\u0000\u029d\u029e\u0007\u0004"+
		"\u0000\u0000\u029e\u029f\u0003F#\u0005\u029f\u02a0\u0006#\uffff\uffff"+
		"\u0000\u02a0\u02ba\u0001\u0000\u0000\u0000\u02a1\u02a2\n\u0003\u0000\u0000"+
		"\u02a2\u02a3\u00053\u0000\u0000\u02a3\u02a4\u0003F#\u0004\u02a4\u02a5"+
		"\u0006#\uffff\uffff\u0000\u02a5\u02ba\u0001\u0000\u0000\u0000\u02a6\u02a7"+
		"\n\u0002\u0000\u0000\u02a7\u02a8\u00054\u0000\u0000\u02a8\u02a9\u0003"+
		"F#\u0003\u02a9\u02aa\u0006#\uffff\uffff\u0000\u02aa\u02ba\u0001\u0000"+
		"\u0000\u0000\u02ab\u02b0\n\u000e\u0000\u0000\u02ac\u02ad\u00056\u0000"+
		"\u0000\u02ad\u02b1\u0006#\uffff\uffff\u0000\u02ae\u02af\u00057\u0000\u0000"+
		"\u02af\u02b1\u0006#\uffff\uffff\u0000\u02b0\u02ac\u0001\u0000\u0000\u0000"+
		"\u02b0\u02ae\u0001\u0000\u0000\u0000\u02b1\u02b2\u0001\u0000\u0000\u0000"+
		"\u02b2\u02ba\u0006#\uffff\uffff\u0000\u02b3\u02b4\n\r\u0000\u0000\u02b4"+
		"\u02b5\u0005<\u0000\u0000\u02b5\u02b6\u0003F#\u0000\u02b6\u02b7\u0005"+
		"=\u0000\u0000\u02b7\u02b8\u0006#\uffff\uffff\u0000\u02b8\u02ba\u0001\u0000"+
		"\u0000\u0000\u02b9\u0288\u0001\u0000\u0000\u0000\u02b9\u028d\u0001\u0000"+
		"\u0000\u0000\u02b9\u0292\u0001\u0000\u0000\u0000\u02b9\u0297\u0001\u0000"+
		"\u0000\u0000\u02b9\u029c\u0001\u0000\u0000\u0000\u02b9\u02a1\u0001\u0000"+
		"\u0000\u0000\u02b9\u02a6\u0001\u0000\u0000\u0000\u02b9\u02ab\u0001\u0000"+
		"\u0000\u0000\u02b9\u02b3\u0001\u0000\u0000\u0000\u02ba\u02bd\u0001\u0000"+
		"\u0000\u0000\u02bb\u02b9\u0001\u0000\u0000\u0000\u02bb\u02bc\u0001\u0000"+
		"\u0000\u0000\u02bcG\u0001\u0000\u0000\u0000\u02bd\u02bb\u0001\u0000\u0000"+
		"\u0000\u02be\u02bf\u0003N\'\u0000\u02bf\u02c0\u0006$\uffff\uffff\u0000"+
		"\u02c0\u02cc\u0001\u0000\u0000\u0000\u02c1\u02c2\u0003L&\u0000\u02c2\u02c3"+
		"\u0006$\uffff\uffff\u0000\u02c3\u02cc\u0001\u0000\u0000\u0000\u02c4\u02c5"+
		"\u0003J%\u0000\u02c5\u02c6\u0006$\uffff\uffff\u0000\u02c6\u02cc\u0001"+
		"\u0000\u0000\u0000\u02c7\u02c8\u0005E\u0000\u0000\u02c8\u02cc\u0006$\uffff"+
		"\uffff\u0000\u02c9\u02ca\u0005\u0007\u0000\u0000\u02ca\u02cc\u0006$\uffff"+
		"\uffff\u0000\u02cb\u02be\u0001\u0000\u0000\u0000\u02cb\u02c1\u0001\u0000"+
		"\u0000\u0000\u02cb\u02c4\u0001\u0000\u0000\u0000\u02cb\u02c7\u0001\u0000"+
		"\u0000\u0000\u02cb\u02c9\u0001\u0000\u0000\u0000\u02ccI\u0001\u0000\u0000"+
		"\u0000\u02cd\u02ce\u0005E\u0000\u0000\u02ce\u02cf\u0005C\u0000\u0000\u02cf"+
		"\u02d0\u0005C\u0000\u0000\u02d0\u02d1\u0005E\u0000\u0000\u02d1\u02d2\u0006"+
		"%\uffff\uffff\u0000\u02d2K\u0001\u0000\u0000\u0000\u02d3\u02e6\u0006&"+
		"\uffff\uffff\u0000\u02d4\u02d5\u0005!\u0000\u0000\u02d5\u02e7\u0006&\uffff"+
		"\uffff\u0000\u02d6\u02d7\u0005\u0018\u0000\u0000\u02d7\u02e7\u0006&\uffff"+
		"\uffff\u0000\u02d8\u02d9\u0005\u0017\u0000\u0000\u02d9\u02e7\u0006&\uffff"+
		"\uffff\u0000\u02da\u02db\u0005\"\u0000\u0000\u02db\u02e7\u0006&\uffff"+
		"\uffff\u0000\u02dc\u02dd\u0005\u001f\u0000\u0000\u02dd\u02e7\u0006&\uffff"+
		"\uffff\u0000\u02de\u02df\u0005\u001e\u0000\u0000\u02df\u02e7\u0006&\uffff"+
		"\uffff\u0000\u02e0\u02e1\u0005\u001d\u0000\u0000\u02e1\u02e7\u0006&\uffff"+
		"\uffff\u0000\u02e2\u02e3\u0005\u0019\u0000\u0000\u02e3\u02e7\u0006&\uffff"+
		"\uffff\u0000\u02e4\u02e5\u0005E\u0000\u0000\u02e5\u02e7\u0006&\uffff\uffff"+
		"\u0000\u02e6\u02d4\u0001\u0000\u0000\u0000\u02e6\u02d6\u0001\u0000\u0000"+
		"\u0000\u02e6\u02d8\u0001\u0000\u0000\u0000\u02e6\u02da\u0001\u0000\u0000"+
		"\u0000\u02e6\u02dc\u0001\u0000\u0000\u0000\u02e6\u02de\u0001\u0000\u0000"+
		"\u0000\u02e6\u02e0\u0001\u0000\u0000\u0000\u02e6\u02e2\u0001\u0000\u0000"+
		"\u0000\u02e6\u02e4\u0001\u0000\u0000\u0000\u02e7\u02e8\u0001\u0000\u0000"+
		"\u0000\u02e8\u02ec\u0005:\u0000\u0000\u02e9\u02ea\u0003D\"\u0000\u02ea"+
		"\u02eb\u0006&\uffff\uffff\u0000\u02eb\u02ed\u0001\u0000\u0000\u0000\u02ec"+
		"\u02e9\u0001\u0000\u0000\u0000\u02ec\u02ed\u0001\u0000\u0000\u0000\u02ed"+
		"\u02ee\u0001\u0000\u0000\u0000\u02ee\u02ef\u0005;\u0000\u0000\u02efM\u0001"+
		"\u0000\u0000\u0000\u02f0\u02f1\u0005D\u0000\u0000\u02f1\u02f9\u0006\'"+
		"\uffff\uffff\u0000\u02f2\u02f3\u0005F\u0000\u0000\u02f3\u02f9\u0006\'"+
		"\uffff\uffff\u0000\u02f4\u02f5\u0005\b\u0000\u0000\u02f5\u02f9\u0006\'"+
		"\uffff\uffff\u0000\u02f6\u02f7\u0005\u000e\u0000\u0000\u02f7\u02f9\u0006"+
		"\'\uffff\uffff\u0000\u02f8\u02f0\u0001\u0000\u0000\u0000\u02f8\u02f2\u0001"+
		"\u0000\u0000\u0000\u02f8\u02f4\u0001\u0000\u0000\u0000\u02f8\u02f6\u0001"+
		"\u0000\u0000\u0000\u02f9O\u0001\u0000\u0000\u00007WYiv|\u0081\u0088\u0096"+
		"\u00a7\u00ad\u00b8\u00c2\u00d3\u00d7\u00e5\u00f2\u00f7\u00ff\u0110\u011b"+
		"\u0134\u0147\u0152\u0159\u017d\u0186\u0197\u01a4\u01c0\u01c2\u01c7\u01da"+
		"\u01dc\u01df\u01f0\u01fe\u0200\u0211\u0221\u0232\u0239\u023d\u0241\u0250"+
		"\u0253\u025b\u026e\u0286\u02b0\u02b9\u02bb\u02cb\u02e6\u02ec\u02f8";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}