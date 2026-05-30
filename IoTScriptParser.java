// Generated from IoTScript.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class IoTScriptParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, SET=16, TO=17, 
		READ=18, EVERY=19, DO=20, IF=21, THEN=22, ELSE=23, DEVICE=24, AS=25, TIME_UNIT=26, 
		BOOL_VAL=27, OP=28, ASSIGN=29, ID=30, NUMBER=31, STRING=32, WS=33, COMMENT=34, 
		BLOCK_COMMENT=35;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_definition = 2, RULE_connection = 3, 
		RULE_dev_decl = 4, RULE_type = 5, RULE_assignment = 6, RULE_value = 7, 
		RULE_read_op = 8, RULE_event_loop = 9, RULE_if_stmt = 10, RULE_condition = 11, 
		RULE_system_call = 12;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "definition", "connection", "dev_decl", "type", 
			"assignment", "value", "read_op", "event_loop", "if_stmt", "condition", 
			"system_call"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "';'", "'define'", "'connect'", "'via'", "'bool'", "'int'", "'float'", 
			"'string'", "'percent'", "'{'", "'}'", "'system'", "'.'", "'('", "')'", 
			"'set'", "'to'", "'read'", "'every'", "'do'", "'if'", "'then'", "'else'", 
			"'device'", "'as'", null, null, null, "'='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, "SET", "TO", "READ", "EVERY", "DO", "IF", "THEN", 
			"ELSE", "DEVICE", "AS", "TIME_UNIT", "BOOL_VAL", "OP", "ASSIGN", "ID", 
			"NUMBER", "STRING", "WS", "COMMENT", "BLOCK_COMMENT"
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
	public String getGrammarFileName() { return "IoTScript.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public IoTScriptParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(27); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(26);
				statement();
				}
				}
				setState(29); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 19468302L) != 0) );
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
	public static class StatementContext extends ParserRuleContext {
		public DefinitionContext definition() {
			return getRuleContext(DefinitionContext.class,0);
		}
		public ConnectionContext connection() {
			return getRuleContext(ConnectionContext.class,0);
		}
		public Dev_declContext dev_decl() {
			return getRuleContext(Dev_declContext.class,0);
		}
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public Event_loopContext event_loop() {
			return getRuleContext(Event_loopContext.class,0);
		}
		public If_stmtContext if_stmt() {
			return getRuleContext(If_stmtContext.class,0);
		}
		public System_callContext system_call() {
			return getRuleContext(System_callContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(39);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__1:
				enterOuterAlt(_localctx, 1);
				{
				setState(31);
				definition();
				}
				break;
			case T__2:
				enterOuterAlt(_localctx, 2);
				{
				setState(32);
				connection();
				}
				break;
			case DEVICE:
				enterOuterAlt(_localctx, 3);
				{
				setState(33);
				dev_decl();
				}
				break;
			case SET:
				enterOuterAlt(_localctx, 4);
				{
				setState(34);
				assignment();
				}
				break;
			case EVERY:
				enterOuterAlt(_localctx, 5);
				{
				setState(35);
				event_loop();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 6);
				{
				setState(36);
				if_stmt();
				}
				break;
			case T__11:
				enterOuterAlt(_localctx, 7);
				{
				setState(37);
				system_call();
				}
				break;
			case T__0:
				enterOuterAlt(_localctx, 8);
				{
				setState(38);
				match(T__0);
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
	public static class DefinitionContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(IoTScriptParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(IoTScriptParser.ASSIGN, 0); }
		public TerminalNode NUMBER() { return getToken(IoTScriptParser.NUMBER, 0); }
		public TerminalNode STRING() { return getToken(IoTScriptParser.STRING, 0); }
		public DefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_definition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefinitionContext definition() throws RecognitionException {
		DefinitionContext _localctx = new DefinitionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_definition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(41);
			match(T__1);
			setState(42);
			match(ID);
			setState(43);
			match(ASSIGN);
			setState(44);
			_la = _input.LA(1);
			if ( !(_la==NUMBER || _la==STRING) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(45);
			match(T__0);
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
	public static class ConnectionContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(IoTScriptParser.STRING, 0); }
		public TerminalNode ID() { return getToken(IoTScriptParser.ID, 0); }
		public ConnectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_connection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterConnection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitConnection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitConnection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConnectionContext connection() throws RecognitionException {
		ConnectionContext _localctx = new ConnectionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_connection);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(47);
			match(T__2);
			setState(48);
			match(STRING);
			setState(49);
			match(T__3);
			setState(50);
			match(ID);
			setState(51);
			match(T__0);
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
	public static class Dev_declContext extends ParserRuleContext {
		public TerminalNode DEVICE() { return getToken(IoTScriptParser.DEVICE, 0); }
		public TerminalNode ID() { return getToken(IoTScriptParser.ID, 0); }
		public TerminalNode AS() { return getToken(IoTScriptParser.AS, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public Dev_declContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dev_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterDev_decl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitDev_decl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitDev_decl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Dev_declContext dev_decl() throws RecognitionException {
		Dev_declContext _localctx = new Dev_declContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_dev_decl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(53);
			match(DEVICE);
			setState(54);
			match(ID);
			setState(55);
			match(AS);
			setState(56);
			type();
			setState(57);
			match(T__0);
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
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(59);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 992L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class AssignmentContext extends ParserRuleContext {
		public TerminalNode SET() { return getToken(IoTScriptParser.SET, 0); }
		public TerminalNode ID() { return getToken(IoTScriptParser.ID, 0); }
		public TerminalNode TO() { return getToken(IoTScriptParser.TO, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterAssignment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitAssignment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitAssignment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_assignment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(61);
			match(SET);
			setState(62);
			match(ID);
			setState(63);
			match(TO);
			setState(64);
			value();
			setState(65);
			match(T__0);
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
	public static class ValueContext extends ParserRuleContext {
		public TerminalNode BOOL_VAL() { return getToken(IoTScriptParser.BOOL_VAL, 0); }
		public TerminalNode NUMBER() { return getToken(IoTScriptParser.NUMBER, 0); }
		public TerminalNode ID() { return getToken(IoTScriptParser.ID, 0); }
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_value);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3355443200L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class Read_opContext extends ParserRuleContext {
		public TerminalNode READ() { return getToken(IoTScriptParser.READ, 0); }
		public TerminalNode ID() { return getToken(IoTScriptParser.ID, 0); }
		public Read_opContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_read_op; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterRead_op(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitRead_op(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitRead_op(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Read_opContext read_op() throws RecognitionException {
		Read_opContext _localctx = new Read_opContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_read_op);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(69);
			match(READ);
			setState(70);
			match(ID);
			setState(71);
			match(T__0);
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
	public static class Event_loopContext extends ParserRuleContext {
		public TerminalNode EVERY() { return getToken(IoTScriptParser.EVERY, 0); }
		public TerminalNode NUMBER() { return getToken(IoTScriptParser.NUMBER, 0); }
		public TerminalNode TIME_UNIT() { return getToken(IoTScriptParser.TIME_UNIT, 0); }
		public TerminalNode DO() { return getToken(IoTScriptParser.DO, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public List<Read_opContext> read_op() {
			return getRuleContexts(Read_opContext.class);
		}
		public Read_opContext read_op(int i) {
			return getRuleContext(Read_opContext.class,i);
		}
		public Event_loopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_event_loop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterEvent_loop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitEvent_loop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitEvent_loop(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Event_loopContext event_loop() throws RecognitionException {
		Event_loopContext _localctx = new Event_loopContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_event_loop);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			match(EVERY);
			setState(74);
			match(NUMBER);
			setState(75);
			match(TIME_UNIT);
			setState(76);
			match(DO);
			setState(77);
			match(T__9);
			setState(82);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 19730446L) != 0)) {
				{
				setState(80);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__0:
				case T__1:
				case T__2:
				case T__11:
				case SET:
				case EVERY:
				case IF:
				case DEVICE:
					{
					setState(78);
					statement();
					}
					break;
				case READ:
					{
					setState(79);
					read_op();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(84);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(85);
			match(T__10);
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
	public static class If_stmtContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(IoTScriptParser.IF, 0); }
		public ConditionContext condition() {
			return getRuleContext(ConditionContext.class,0);
		}
		public TerminalNode THEN() { return getToken(IoTScriptParser.THEN, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(IoTScriptParser.ELSE, 0); }
		public If_stmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_if_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterIf_stmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitIf_stmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitIf_stmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final If_stmtContext if_stmt() throws RecognitionException {
		If_stmtContext _localctx = new If_stmtContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_if_stmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(87);
			match(IF);
			setState(88);
			condition();
			setState(89);
			match(THEN);
			setState(90);
			match(T__9);
			setState(92); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(91);
				statement();
				}
				}
				setState(94); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 19468302L) != 0) );
			setState(96);
			match(T__10);
			setState(106);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(97);
				match(ELSE);
				setState(98);
				match(T__9);
				setState(100); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(99);
					statement();
					}
					}
					setState(102); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 19468302L) != 0) );
				setState(104);
				match(T__10);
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
	public static class ConditionContext extends ParserRuleContext {
		public TerminalNode OP() { return getToken(IoTScriptParser.OP, 0); }
		public List<TerminalNode> ID() { return getTokens(IoTScriptParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(IoTScriptParser.ID, i);
		}
		public List<TerminalNode> NUMBER() { return getTokens(IoTScriptParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(IoTScriptParser.NUMBER, i);
		}
		public List<TerminalNode> BOOL_VAL() { return getTokens(IoTScriptParser.BOOL_VAL); }
		public TerminalNode BOOL_VAL(int i) {
			return getToken(IoTScriptParser.BOOL_VAL, i);
		}
		public ConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionContext condition() throws RecognitionException {
		ConditionContext _localctx = new ConditionContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_condition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(108);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3355443200L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(109);
			match(OP);
			setState(110);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 3355443200L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class System_callContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(IoTScriptParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(IoTScriptParser.ID, i);
		}
		public TerminalNode STRING() { return getToken(IoTScriptParser.STRING, 0); }
		public System_callContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_system_call; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).enterSystem_call(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTScriptListener ) ((IoTScriptListener)listener).exitSystem_call(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IoTScriptVisitor ) return ((IoTScriptVisitor<? extends T>)visitor).visitSystem_call(this);
			else return visitor.visitChildren(this);
		}
	}

	public final System_callContext system_call() throws RecognitionException {
		System_callContext _localctx = new System_callContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_system_call);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(112);
			match(T__11);
			setState(113);
			match(T__12);
			setState(114);
			match(ID);
			setState(115);
			match(T__13);
			setState(116);
			_la = _input.LA(1);
			if ( !(_la==ID || _la==STRING) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(117);
			match(T__14);
			setState(118);
			match(T__0);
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

	public static final String _serializedATN =
		"\u0004\u0001#y\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002"+
		"\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005"+
		"\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007"+
		"\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002\f\u0007"+
		"\f\u0001\u0000\u0004\u0000\u001c\b\u0000\u000b\u0000\f\u0000\u001d\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0003\u0001(\b\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005\tQ\b\t\n\t\f\tT\t\t\u0001\t\u0001"+
		"\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0004\n]\b\n\u000b\n\f\n^\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0004\ne\b\n\u000b\n\f\nf\u0001\n\u0001\n\u0003"+
		"\nk\b\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0000\u0000"+
		"\r\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u0000"+
		"\u0004\u0001\u0000\u001f \u0001\u0000\u0005\t\u0002\u0000\u001b\u001b"+
		"\u001e\u001f\u0002\u0000\u001e\u001e  x\u0000\u001b\u0001\u0000\u0000"+
		"\u0000\u0002\'\u0001\u0000\u0000\u0000\u0004)\u0001\u0000\u0000\u0000"+
		"\u0006/\u0001\u0000\u0000\u0000\b5\u0001\u0000\u0000\u0000\n;\u0001\u0000"+
		"\u0000\u0000\f=\u0001\u0000\u0000\u0000\u000eC\u0001\u0000\u0000\u0000"+
		"\u0010E\u0001\u0000\u0000\u0000\u0012I\u0001\u0000\u0000\u0000\u0014W"+
		"\u0001\u0000\u0000\u0000\u0016l\u0001\u0000\u0000\u0000\u0018p\u0001\u0000"+
		"\u0000\u0000\u001a\u001c\u0003\u0002\u0001\u0000\u001b\u001a\u0001\u0000"+
		"\u0000\u0000\u001c\u001d\u0001\u0000\u0000\u0000\u001d\u001b\u0001\u0000"+
		"\u0000\u0000\u001d\u001e\u0001\u0000\u0000\u0000\u001e\u0001\u0001\u0000"+
		"\u0000\u0000\u001f(\u0003\u0004\u0002\u0000 (\u0003\u0006\u0003\u0000"+
		"!(\u0003\b\u0004\u0000\"(\u0003\f\u0006\u0000#(\u0003\u0012\t\u0000$("+
		"\u0003\u0014\n\u0000%(\u0003\u0018\f\u0000&(\u0005\u0001\u0000\u0000\'"+
		"\u001f\u0001\u0000\u0000\u0000\' \u0001\u0000\u0000\u0000\'!\u0001\u0000"+
		"\u0000\u0000\'\"\u0001\u0000\u0000\u0000\'#\u0001\u0000\u0000\u0000\'"+
		"$\u0001\u0000\u0000\u0000\'%\u0001\u0000\u0000\u0000\'&\u0001\u0000\u0000"+
		"\u0000(\u0003\u0001\u0000\u0000\u0000)*\u0005\u0002\u0000\u0000*+\u0005"+
		"\u001e\u0000\u0000+,\u0005\u001d\u0000\u0000,-\u0007\u0000\u0000\u0000"+
		"-.\u0005\u0001\u0000\u0000.\u0005\u0001\u0000\u0000\u0000/0\u0005\u0003"+
		"\u0000\u000001\u0005 \u0000\u000012\u0005\u0004\u0000\u000023\u0005\u001e"+
		"\u0000\u000034\u0005\u0001\u0000\u00004\u0007\u0001\u0000\u0000\u0000"+
		"56\u0005\u0018\u0000\u000067\u0005\u001e\u0000\u000078\u0005\u0019\u0000"+
		"\u000089\u0003\n\u0005\u00009:\u0005\u0001\u0000\u0000:\t\u0001\u0000"+
		"\u0000\u0000;<\u0007\u0001\u0000\u0000<\u000b\u0001\u0000\u0000\u0000"+
		"=>\u0005\u0010\u0000\u0000>?\u0005\u001e\u0000\u0000?@\u0005\u0011\u0000"+
		"\u0000@A\u0003\u000e\u0007\u0000AB\u0005\u0001\u0000\u0000B\r\u0001\u0000"+
		"\u0000\u0000CD\u0007\u0002\u0000\u0000D\u000f\u0001\u0000\u0000\u0000"+
		"EF\u0005\u0012\u0000\u0000FG\u0005\u001e\u0000\u0000GH\u0005\u0001\u0000"+
		"\u0000H\u0011\u0001\u0000\u0000\u0000IJ\u0005\u0013\u0000\u0000JK\u0005"+
		"\u001f\u0000\u0000KL\u0005\u001a\u0000\u0000LM\u0005\u0014\u0000\u0000"+
		"MR\u0005\n\u0000\u0000NQ\u0003\u0002\u0001\u0000OQ\u0003\u0010\b\u0000"+
		"PN\u0001\u0000\u0000\u0000PO\u0001\u0000\u0000\u0000QT\u0001\u0000\u0000"+
		"\u0000RP\u0001\u0000\u0000\u0000RS\u0001\u0000\u0000\u0000SU\u0001\u0000"+
		"\u0000\u0000TR\u0001\u0000\u0000\u0000UV\u0005\u000b\u0000\u0000V\u0013"+
		"\u0001\u0000\u0000\u0000WX\u0005\u0015\u0000\u0000XY\u0003\u0016\u000b"+
		"\u0000YZ\u0005\u0016\u0000\u0000Z\\\u0005\n\u0000\u0000[]\u0003\u0002"+
		"\u0001\u0000\\[\u0001\u0000\u0000\u0000]^\u0001\u0000\u0000\u0000^\\\u0001"+
		"\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000"+
		"`j\u0005\u000b\u0000\u0000ab\u0005\u0017\u0000\u0000bd\u0005\n\u0000\u0000"+
		"ce\u0003\u0002\u0001\u0000dc\u0001\u0000\u0000\u0000ef\u0001\u0000\u0000"+
		"\u0000fd\u0001\u0000\u0000\u0000fg\u0001\u0000\u0000\u0000gh\u0001\u0000"+
		"\u0000\u0000hi\u0005\u000b\u0000\u0000ik\u0001\u0000\u0000\u0000ja\u0001"+
		"\u0000\u0000\u0000jk\u0001\u0000\u0000\u0000k\u0015\u0001\u0000\u0000"+
		"\u0000lm\u0007\u0002\u0000\u0000mn\u0005\u001c\u0000\u0000no\u0007\u0002"+
		"\u0000\u0000o\u0017\u0001\u0000\u0000\u0000pq\u0005\f\u0000\u0000qr\u0005"+
		"\r\u0000\u0000rs\u0005\u001e\u0000\u0000st\u0005\u000e\u0000\u0000tu\u0007"+
		"\u0003\u0000\u0000uv\u0005\u000f\u0000\u0000vw\u0005\u0001\u0000\u0000"+
		"w\u0019\u0001\u0000\u0000\u0000\u0007\u001d\'PR^fj";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}