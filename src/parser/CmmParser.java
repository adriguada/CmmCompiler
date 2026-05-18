// Generated from D:/Workspaces/DLP/CmmCompiler/src/parser/Cmm.g4 by ANTLR 4.13.2
package parser;

    import ast.*;
    import ast.definitions.*;
    import ast.statements.*;
    import ast.expressions.*;
    import ast.types.*;
    import ast.expStmt.*;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class CmmParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, T__32=33, T__33=34, T__34=35, T__35=36, T__36=37, T__37=38, 
		T__38=39, T__39=40, T__40=41, T__41=42, ID=43, INT_CONSTANT=44, CHAR_CONSTANT=45, 
		REAL_CONSTANT=46, WHITE_SPACE=47, LINE_COMMENT=48, BLOCK_COMMENT=49;
	public static final int
		RULE_program = 0, RULE_main = 1, RULE_definitions = 2, RULE_varDefinitions = 3, 
		RULE_type = 4, RULE_builtin = 5, RULE_statements = 6, RULE_expression = 7, 
		RULE_funcInvocation = 8, RULE_block = 9;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "main", "definitions", "varDefinitions", "type", "builtin", 
			"statements", "expression", "funcInvocation", "block"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'void'", "'main'", "'('", "','", "')'", "'{'", "'}'", "';'", "'struct'", 
			"'['", "']'", "'char'", "'int'", "'double'", "'return'", "'read'", "'write'", 
			"'while'", "'if'", "'else'", "'+'", "'-'", "'*'", "'/'", "'%'", "'&'", 
			"'|'", "'='", "'.'", "'++'", "'--'", "'>'", "'<'", "'=='", "'<='", "'>='", 
			"'!='", "'||'", "'&&'", "'?'", "':'", "'!'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, "ID", "INT_CONSTANT", "CHAR_CONSTANT", 
			"REAL_CONSTANT", "WHITE_SPACE", "LINE_COMMENT", "BLOCK_COMMENT"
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
	public String getGrammarFileName() { return "Cmm.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public CmmParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public Program ast;
		public List<Definition> defs = new ArrayList<>();
		public DefinitionsContext def;
		public MainContext main;
		public MainContext main() {
			return getRuleContext(MainContext.class,0);
		}
		public TerminalNode EOF() { return getToken(CmmParser.EOF, 0); }
		public List<DefinitionsContext> definitions() {
			return getRuleContexts(DefinitionsContext.class);
		}
		public DefinitionsContext definitions(int i) {
			return getRuleContext(DefinitionsContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(25);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(20);
					((ProgramContext)_localctx).def = definitions();
					_localctx.defs.addAll(((ProgramContext)_localctx).def.ast); 
					}
					} 
				}
				setState(27);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			setState(28);
			((ProgramContext)_localctx).main = main();
			setState(29);
			match(EOF);
			 ((ProgramContext)_localctx).ast =  new Program(((ProgramContext)_localctx).main.ast, _localctx.defs); 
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
		public FuncDefinition ast;
		public List<VarDefinition> params = new ArrayList<>();
		public List<Statement> stmts = new ArrayList<>();
		public List<VarDefinition> vars = new ArrayList<>();
		public Token id;
		public BuiltinContext bi1;
		public Token id1;
		public BuiltinContext bi2;
		public Token id2;
		public VarDefinitionsContext vd;
		public StatementsContext st;
		public List<BuiltinContext> builtin() {
			return getRuleContexts(BuiltinContext.class);
		}
		public BuiltinContext builtin(int i) {
			return getRuleContext(BuiltinContext.class,i);
		}
		public List<TerminalNode> ID() { return getTokens(CmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(CmmParser.ID, i);
		}
		public List<VarDefinitionsContext> varDefinitions() {
			return getRuleContexts(VarDefinitionsContext.class);
		}
		public VarDefinitionsContext varDefinitions(int i) {
			return getRuleContext(VarDefinitionsContext.class,i);
		}
		public List<StatementsContext> statements() {
			return getRuleContexts(StatementsContext.class);
		}
		public StatementsContext statements(int i) {
			return getRuleContext(StatementsContext.class,i);
		}
		public MainContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_main; }
	}

	public final MainContext main() throws RecognitionException {
		MainContext _localctx = new MainContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_main);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(32);
			match(T__0);
			setState(33);
			((MainContext)_localctx).id = match(T__1);
			setState(34);
			match(T__2);
			setState(48);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 28672L) != 0)) {
				{
				setState(35);
				((MainContext)_localctx).bi1 = builtin();
				setState(36);
				((MainContext)_localctx).id1 = match(ID);
				 _localctx.params.add(new VarDefinition(((MainContext)_localctx).id1.getLine(), ((MainContext)_localctx).id1.getCharPositionInLine()+1, ((MainContext)_localctx).bi1.ast, (((MainContext)_localctx).id1!=null?((MainContext)_localctx).id1.getText():null))); 
				setState(45);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__3) {
					{
					{
					setState(38);
					match(T__3);
					setState(39);
					((MainContext)_localctx).bi2 = builtin();
					setState(40);
					((MainContext)_localctx).id2 = match(ID);
					 _localctx.params.add(new VarDefinition(((MainContext)_localctx).id2.getLine(), ((MainContext)_localctx).id2.getCharPositionInLine()+1, ((MainContext)_localctx).bi2.ast, (((MainContext)_localctx).id2!=null?((MainContext)_localctx).id2.getText():null))); 
					}
					}
					setState(47);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(50);
			match(T__4);
			setState(51);
			match(T__5);
			setState(60);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 136342668309000L) != 0)) {
				{
				setState(58);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__8:
				case T__11:
				case T__12:
				case T__13:
					{
					setState(52);
					((MainContext)_localctx).vd = varDefinitions();
					 _localctx.vars.addAll(((MainContext)_localctx).vd.ast); 
					}
					break;
				case T__2:
				case T__14:
				case T__15:
				case T__16:
				case T__17:
				case T__18:
				case T__21:
				case T__29:
				case T__30:
				case T__41:
				case ID:
				case INT_CONSTANT:
				case CHAR_CONSTANT:
				case REAL_CONSTANT:
					{
					setState(55);
					((MainContext)_localctx).st = statements();
					 _localctx.stmts.addAll(((MainContext)_localctx).st.ast); 
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(62);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(63);
			match(T__6);
			 ((MainContext)_localctx).ast =  new FuncDefinition(((MainContext)_localctx).id.getLine(), ((MainContext)_localctx).id.getCharPositionInLine()+1, new VoidType(), (((MainContext)_localctx).id!=null?((MainContext)_localctx).id.getText():null), _localctx.params, _localctx.stmts, _localctx.vars); 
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
	public static class DefinitionsContext extends ParserRuleContext {
		public List<Definition> ast = new ArrayList<>();
		public List<VarDefinition> params = new ArrayList<>();
		public List<Statement> stmts = new ArrayList<>();
		public List<VarDefinition> vars = new ArrayList<>();
		public Type returnType;
		public TypeContext type;
		public Token id;
		public BuiltinContext bi1;
		public Token id1;
		public BuiltinContext bi2;
		public Token id2;
		public VarDefinitionsContext vd;
		public StatementsContext st;
		public VarDefinitionsContext varDefinitions;
		public List<TerminalNode> ID() { return getTokens(CmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(CmmParser.ID, i);
		}
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<BuiltinContext> builtin() {
			return getRuleContexts(BuiltinContext.class);
		}
		public BuiltinContext builtin(int i) {
			return getRuleContext(BuiltinContext.class,i);
		}
		public List<VarDefinitionsContext> varDefinitions() {
			return getRuleContexts(VarDefinitionsContext.class);
		}
		public VarDefinitionsContext varDefinitions(int i) {
			return getRuleContext(VarDefinitionsContext.class,i);
		}
		public List<StatementsContext> statements() {
			return getRuleContexts(StatementsContext.class);
		}
		public StatementsContext statements(int i) {
			return getRuleContext(StatementsContext.class,i);
		}
		public DefinitionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_definitions; }
	}

	public final DefinitionsContext definitions() throws RecognitionException {
		DefinitionsContext _localctx = new DefinitionsContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_definitions);
		int _la;
		try {
			setState(108);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(71);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__8:
				case T__11:
				case T__12:
				case T__13:
					{
					setState(66);
					((DefinitionsContext)_localctx).type = type(0);
					 ((DefinitionsContext)_localctx).returnType =  ((DefinitionsContext)_localctx).type.ast; 
					}
					break;
				case T__0:
					{
					setState(69);
					match(T__0);
					 ((DefinitionsContext)_localctx).returnType =  new VoidType(); 
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(73);
				((DefinitionsContext)_localctx).id = match(ID);
				setState(74);
				match(T__2);
				setState(88);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 28672L) != 0)) {
					{
					setState(75);
					((DefinitionsContext)_localctx).bi1 = builtin();
					setState(76);
					((DefinitionsContext)_localctx).id1 = match(ID);
					 _localctx.params.add(new VarDefinition(((DefinitionsContext)_localctx).id1.getLine(), ((DefinitionsContext)_localctx).id1.getCharPositionInLine()+1, ((DefinitionsContext)_localctx).bi1.ast, (((DefinitionsContext)_localctx).id1!=null?((DefinitionsContext)_localctx).id1.getText():null))); 
					setState(85);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__3) {
						{
						{
						setState(78);
						match(T__3);
						setState(79);
						((DefinitionsContext)_localctx).bi2 = builtin();
						setState(80);
						((DefinitionsContext)_localctx).id2 = match(ID);
						 _localctx.params.add(new VarDefinition(((DefinitionsContext)_localctx).id2.getLine(), ((DefinitionsContext)_localctx).id2.getCharPositionInLine()+1, ((DefinitionsContext)_localctx).bi2.ast, (((DefinitionsContext)_localctx).id2!=null?((DefinitionsContext)_localctx).id2.getText():null))); 
						}
						}
						setState(87);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(90);
				match(T__4);
				setState(91);
				match(T__5);
				setState(100);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 136342668309000L) != 0)) {
					{
					setState(98);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case T__8:
					case T__11:
					case T__12:
					case T__13:
						{
						setState(92);
						((DefinitionsContext)_localctx).vd = varDefinitions();
						 _localctx.vars.addAll(((DefinitionsContext)_localctx).vd.ast); 
						}
						break;
					case T__2:
					case T__14:
					case T__15:
					case T__16:
					case T__17:
					case T__18:
					case T__21:
					case T__29:
					case T__30:
					case T__41:
					case ID:
					case INT_CONSTANT:
					case CHAR_CONSTANT:
					case REAL_CONSTANT:
						{
						setState(95);
						((DefinitionsContext)_localctx).st = statements();
						 _localctx.stmts.addAll(((DefinitionsContext)_localctx).st.ast); 
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					setState(102);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(103);
				match(T__6);
				 _localctx.ast.add(new FuncDefinition(((DefinitionsContext)_localctx).id.getLine(), ((DefinitionsContext)_localctx).id.getCharPositionInLine()+1, _localctx.returnType, (((DefinitionsContext)_localctx).id!=null?((DefinitionsContext)_localctx).id.getText():null), _localctx.params, _localctx.stmts, _localctx.vars)); 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(105);
				((DefinitionsContext)_localctx).varDefinitions = varDefinitions();
				 _localctx.ast.addAll(((DefinitionsContext)_localctx).varDefinitions.ast); 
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
	public static class VarDefinitionsContext extends ParserRuleContext {
		public List<VarDefinition> ast = new ArrayList<>();
		public TypeContext type;
		public Token id1;
		public Token id2;
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<TerminalNode> ID() { return getTokens(CmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(CmmParser.ID, i);
		}
		public VarDefinitionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varDefinitions; }
	}

	public final VarDefinitionsContext varDefinitions() throws RecognitionException {
		VarDefinitionsContext _localctx = new VarDefinitionsContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_varDefinitions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(110);
			((VarDefinitionsContext)_localctx).type = type(0);
			setState(111);
			((VarDefinitionsContext)_localctx).id1 = match(ID);
			 _localctx.ast.add(new VarDefinition(((VarDefinitionsContext)_localctx).id1.getLine(), ((VarDefinitionsContext)_localctx).id1.getCharPositionInLine()+1, ((VarDefinitionsContext)_localctx).type.ast, (((VarDefinitionsContext)_localctx).id1!=null?((VarDefinitionsContext)_localctx).id1.getText():null))); 
			setState(118);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__3) {
				{
				{
				setState(113);
				match(T__3);
				setState(114);
				((VarDefinitionsContext)_localctx).id2 = match(ID);
				 _localctx.ast.add(new VarDefinition(((VarDefinitionsContext)_localctx).id2.getLine(), ((VarDefinitionsContext)_localctx).id2.getCharPositionInLine()+1, ((VarDefinitionsContext)_localctx).type.ast, (((VarDefinitionsContext)_localctx).id2!=null?((VarDefinitionsContext)_localctx).id2.getText():null))); 
				}
				}
				setState(120);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(121);
			match(T__7);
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
		public Type ast;
		public List<RecordField> fields = new ArrayList<>();
		public RecordField rfield;
		public TypeContext t1;
		public TypeContext type;
		public Token id1;
		public Token id2;
		public BuiltinContext builtin;
		public ExpressionContext e1;
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public List<TerminalNode> ID() { return getTokens(CmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(CmmParser.ID, i);
		}
		public BuiltinContext builtin() {
			return getRuleContext(BuiltinContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
	}

	public final TypeContext type() throws RecognitionException {
		return type(0);
	}

	private TypeContext type(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		TypeContext _localctx = new TypeContext(_ctx, _parentState);
		TypeContext _prevctx = _localctx;
		int _startState = 8;
		enterRecursionRule(_localctx, 8, RULE_type, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(149);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__8:
				{
				setState(124);
				match(T__8);
				setState(125);
				match(T__5);
				setState(141);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 29184L) != 0)) {
					{
					{
					setState(126);
					((TypeContext)_localctx).type = type(0);
					setState(127);
					((TypeContext)_localctx).id1 = match(ID);

					                                    ((TypeContext)_localctx).rfield =  new RecordField(((TypeContext)_localctx).id1.getLine(), ((TypeContext)_localctx).id1.getCharPositionInLine()+1, ((TypeContext)_localctx).type.ast, (((TypeContext)_localctx).id1!=null?((TypeContext)_localctx).id1.getText():null));
					                                    if (_localctx.fields.contains(_localctx.rfield))
					                                        new ErrorType(((TypeContext)_localctx).id1.getLine(), ((TypeContext)_localctx).id1.getCharPositionInLine()+1, ("Field '" + (((TypeContext)_localctx).id1!=null?((TypeContext)_localctx).id1.getText():null) + "' has already been defined in this record"));
					                                    else
					                                        _localctx.fields.add(_localctx.rfield);
					                                
					setState(134);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__3) {
						{
						{
						setState(129);
						match(T__3);
						setState(130);
						((TypeContext)_localctx).id2 = match(ID);

						                        ((TypeContext)_localctx).rfield =  new RecordField(((TypeContext)_localctx).id2.getLine(), ((TypeContext)_localctx).id2.getCharPositionInLine()+1, ((TypeContext)_localctx).type.ast, (((TypeContext)_localctx).id2!=null?((TypeContext)_localctx).id2.getText():null));
						                        if (_localctx.fields.contains(_localctx.rfield))
						                            new ErrorType(((TypeContext)_localctx).id2.getLine(), ((TypeContext)_localctx).id2.getCharPositionInLine()+1, ("Field '" + (((TypeContext)_localctx).id2!=null?((TypeContext)_localctx).id2.getText():null) + "' has already been defined in this record"));
						                        else
						                            _localctx.fields.add(_localctx.rfield);
						                  
						}
						}
						setState(136);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(137);
					match(T__7);
					}
					}
					setState(143);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(144);
				match(T__6);
				 ((TypeContext)_localctx).ast =  new RecordType(_localctx.fields); 
				}
				break;
			case T__11:
			case T__12:
			case T__13:
				{
				setState(146);
				((TypeContext)_localctx).builtin = builtin();
				 ((TypeContext)_localctx).ast =  ((TypeContext)_localctx).builtin.ast; 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(159);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,15,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new TypeContext(_parentctx, _parentState);
					_localctx.t1 = _prevctx;
					pushNewRecursionContext(_localctx, _startState, RULE_type);
					setState(151);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(152);
					match(T__9);
					setState(153);
					((TypeContext)_localctx).e1 = expression(0);
					setState(154);
					match(T__10);

					                                                      if (((TypeContext)_localctx).e1.ast instanceof IntLiteral)
					                                                          if (((IntLiteral) ((TypeContext)_localctx).e1.ast).value >= 0)
					                                                              ((TypeContext)_localctx).ast =  ArrayType.create(((TypeContext)_localctx).t1.ast, ((TypeContext)_localctx).e1.ast);
					                                                          else
					                                                              new ErrorType(((TypeContext)_localctx).e1.ast.getLine(), ((TypeContext)_localctx).e1.ast.getColumn(), "The size of an array must be a positive number");
					                                                      else
					                                                          new ErrorType(((TypeContext)_localctx).e1.ast.getLine(), ((TypeContext)_localctx).e1.ast.getColumn(), "The size of an array must be an int");
					                                                 
					}
					} 
				}
				setState(161);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,15,_ctx);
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
	public static class BuiltinContext extends ParserRuleContext {
		public Type ast;
		public BuiltinContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_builtin; }
	}

	public final BuiltinContext builtin() throws RecognitionException {
		BuiltinContext _localctx = new BuiltinContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_builtin);
		try {
			setState(168);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__11:
				enterOuterAlt(_localctx, 1);
				{
				setState(162);
				match(T__11);
				 ((BuiltinContext)_localctx).ast =  CharType.getInstance(); 
				}
				break;
			case T__12:
				enterOuterAlt(_localctx, 2);
				{
				setState(164);
				match(T__12);
				 ((BuiltinContext)_localctx).ast =  IntType.getInstance(); 
				}
				break;
			case T__13:
				enterOuterAlt(_localctx, 3);
				{
				setState(166);
				match(T__13);
				 ((BuiltinContext)_localctx).ast =  DoubleType.getInstance(); 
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
	public static class StatementsContext extends ParserRuleContext {
		public List<Statement> ast = new ArrayList<>();
		public Token stmt;
		public ExpressionContext e1;
		public ExpressionContext e2;
		public BlockContext block;
		public BlockContext b1;
		public BlockContext b2;
		public Token op;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public StatementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statements; }
	}

	public final StatementsContext statements() throws RecognitionException {
		StatementsContext _localctx = new StatementsContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_statements);
		int _la;
		try {
			setState(237);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(170);
				((StatementsContext)_localctx).stmt = match(T__14);
				setState(171);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(172);
				match(T__7);
				 _localctx.ast.add(new Return(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast)); 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(175);
				((StatementsContext)_localctx).stmt = match(T__15);
				setState(176);
				((StatementsContext)_localctx).e1 = expression(0);
				 _localctx.ast.add(new Read(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast)); 
				setState(184);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__3) {
					{
					{
					setState(178);
					match(T__3);
					setState(179);
					((StatementsContext)_localctx).e2 = expression(0);
					 _localctx.ast.add(new Read(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e2.ast)); 
					}
					}
					setState(186);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(187);
				match(T__7);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(189);
				((StatementsContext)_localctx).stmt = match(T__16);
				setState(190);
				((StatementsContext)_localctx).e1 = expression(0);
				 _localctx.ast.add(new Write(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast)); 
				setState(198);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__3) {
					{
					{
					setState(192);
					match(T__3);
					setState(193);
					((StatementsContext)_localctx).e2 = expression(0);
					 _localctx.ast.add(new Write(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e2.ast)); 
					}
					}
					setState(200);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(201);
				match(T__7);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(203);
				((StatementsContext)_localctx).stmt = match(T__17);
				setState(204);
				match(T__2);
				setState(205);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(206);
				match(T__4);
				setState(207);
				((StatementsContext)_localctx).block = block();
				 _localctx.ast.add(new While(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast, ((StatementsContext)_localctx).block.ast)); 
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(210);
				((StatementsContext)_localctx).stmt = match(T__18);
				setState(211);
				match(T__2);
				setState(212);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(213);
				match(T__4);
				setState(214);
				((StatementsContext)_localctx).b1 = block();
				 _localctx.ast.add(new IfElse(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast, ((StatementsContext)_localctx).b1.ast)); 
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(217);
				((StatementsContext)_localctx).stmt = match(T__18);
				setState(218);
				match(T__2);
				setState(219);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(220);
				match(T__4);
				setState(221);
				((StatementsContext)_localctx).b1 = block();
				setState(222);
				match(T__19);
				setState(223);
				((StatementsContext)_localctx).b2 = block();
				 _localctx.ast.add(new IfElse(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast, ((StatementsContext)_localctx).b1.ast, ((StatementsContext)_localctx).b2.ast)); 
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(226);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(227);
				((StatementsContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 266338304L) != 0)) ) {
					((StatementsContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(228);
				match(T__27);
				setState(229);
				((StatementsContext)_localctx).e2 = expression(0);
				setState(230);
				match(T__7);
				 _localctx.ast.add(new CompAssignment(((StatementsContext)_localctx).e1.ast.getLine(), ((StatementsContext)_localctx).e1.ast.getColumn(), ((StatementsContext)_localctx).e1.ast, (((StatementsContext)_localctx).op!=null?((StatementsContext)_localctx).op.getText():null), ((StatementsContext)_localctx).e2.ast)); 
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(233);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(234);
				match(T__7);
				 _localctx.ast.add((Statement) ((StatementsContext)_localctx).e1.ast); 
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
	public static class ExpressionContext extends ParserRuleContext {
		public Expression ast;
		public ExpressionContext e1;
		public BuiltinContext bi;
		public FuncInvocationContext funcInvocation;
		public Token op;
		public Token ID;
		public Token i1;
		public Token r1;
		public Token c1;
		public ExpressionContext e2;
		public ExpressionContext e3;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public BuiltinContext builtin() {
			return getRuleContext(BuiltinContext.class,0);
		}
		public FuncInvocationContext funcInvocation() {
			return getRuleContext(FuncInvocationContext.class,0);
		}
		public TerminalNode ID() { return getToken(CmmParser.ID, 0); }
		public TerminalNode INT_CONSTANT() { return getToken(CmmParser.INT_CONSTANT, 0); }
		public TerminalNode REAL_CONSTANT() { return getToken(CmmParser.REAL_CONSTANT, 0); }
		public TerminalNode CHAR_CONSTANT() { return getToken(CmmParser.CHAR_CONSTANT, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 14;
		enterRecursionRule(_localctx, 14, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(274);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
			case 1:
				{
				setState(240);
				match(T__2);
				setState(241);
				((ExpressionContext)_localctx).e1 = expression(0);
				setState(242);
				match(T__4);
				 ((ExpressionContext)_localctx).ast =  ((ExpressionContext)_localctx).e1.ast; 
				}
				break;
			case 2:
				{
				setState(245);
				match(T__2);
				setState(246);
				((ExpressionContext)_localctx).bi = builtin();
				setState(247);
				match(T__4);
				setState(248);
				((ExpressionContext)_localctx).e1 = expression(18);
				 ((ExpressionContext)_localctx).ast =  new Cast(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).bi.ast, ((ExpressionContext)_localctx).e1.ast); 
				}
				break;
			case 3:
				{
				setState(251);
				((ExpressionContext)_localctx).funcInvocation = funcInvocation();
				 ((ExpressionContext)_localctx).ast =  ((ExpressionContext)_localctx).funcInvocation.ast; 
				}
				break;
			case 4:
				{
				setState(254);
				((ExpressionContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==T__29 || _la==T__30) ) {
					((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(255);
				((ExpressionContext)_localctx).e1 = expression(14);
				 ((ExpressionContext)_localctx).ast =  new Increment(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e1.ast, null); 
				}
				break;
			case 5:
				{
				setState(258);
				match(T__21);
				setState(259);
				((ExpressionContext)_localctx).e1 = expression(7);
				 ((ExpressionContext)_localctx).ast =  new UnaryMinus(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast); 
				}
				break;
			case 6:
				{
				setState(262);
				match(T__41);
				setState(263);
				((ExpressionContext)_localctx).e1 = expression(6);
				 ((ExpressionContext)_localctx).ast =  new Negation(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast); 
				}
				break;
			case 7:
				{
				setState(266);
				((ExpressionContext)_localctx).ID = match(ID);
				 ((ExpressionContext)_localctx).ast =  new Variable(((ExpressionContext)_localctx).ID.getLine(), ((ExpressionContext)_localctx).ID.getCharPositionInLine()+1, (((ExpressionContext)_localctx).ID!=null?((ExpressionContext)_localctx).ID.getText():null)); 
				}
				break;
			case 8:
				{
				setState(268);
				((ExpressionContext)_localctx).i1 = match(INT_CONSTANT);
				 ((ExpressionContext)_localctx).ast =  new IntLiteral(((ExpressionContext)_localctx).i1.getLine(), ((ExpressionContext)_localctx).i1.getCharPositionInLine()+1, LexerHelper.lexemeToInt((((ExpressionContext)_localctx).i1!=null?((ExpressionContext)_localctx).i1.getText():null))); 
				}
				break;
			case 9:
				{
				setState(270);
				((ExpressionContext)_localctx).r1 = match(REAL_CONSTANT);
				 ((ExpressionContext)_localctx).ast =  new DoubleLiteral(((ExpressionContext)_localctx).r1.getLine(), ((ExpressionContext)_localctx).r1.getCharPositionInLine()+1, LexerHelper.lexemeToDouble((((ExpressionContext)_localctx).r1!=null?((ExpressionContext)_localctx).r1.getText():null))); 
				}
				break;
			case 10:
				{
				setState(272);
				((ExpressionContext)_localctx).c1 = match(CHAR_CONSTANT);
				 ((ExpressionContext)_localctx).ast =  new CharLiteral(((ExpressionContext)_localctx).c1.getLine(), ((ExpressionContext)_localctx).c1.getCharPositionInLine()+1, LexerHelper.lexemeToChar((((ExpressionContext)_localctx).c1!=null?((ExpressionContext)_localctx).c1.getText():null))); 
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(323);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(321);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(276);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(277);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 58720256L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(278);
						((ExpressionContext)_localctx).e2 = expression(13);
						 ((ExpressionContext)_localctx).ast =  new Arithmetic(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(281);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(282);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__20 || _la==T__21) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(283);
						((ExpressionContext)_localctx).e2 = expression(12);
						 ((ExpressionContext)_localctx).ast =  new Arithmetic(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(286);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(287);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 270582939648L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(288);
						((ExpressionContext)_localctx).e2 = expression(11);
						 ((ExpressionContext)_localctx).ast =  new Comparison(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(291);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(292);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__37 || _la==T__38) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(293);
						((ExpressionContext)_localctx).e2 = expression(10);
						 ((ExpressionContext)_localctx).ast =  new Logical(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(296);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(297);
						match(T__39);
						setState(298);
						((ExpressionContext)_localctx).e2 = expression(0);
						setState(299);
						match(T__40);
						setState(300);
						((ExpressionContext)_localctx).e3 = expression(8);
						 ((ExpressionContext)_localctx).ast =  new TernaryOp(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast, ((ExpressionContext)_localctx).e3.ast); 
						}
						break;
					case 6:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(303);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(304);
						match(T__27);
						setState(305);
						((ExpressionContext)_localctx).e2 = expression(5);
						 ((ExpressionContext)_localctx).ast =  new Assignment(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 7:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(308);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(309);
						match(T__9);
						setState(310);
						((ExpressionContext)_localctx).e2 = expression(0);
						setState(311);
						match(T__10);
						 ((ExpressionContext)_localctx).ast =  new Indexing(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 8:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(314);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(315);
						match(T__28);
						setState(316);
						((ExpressionContext)_localctx).ID = match(ID);
						 ((ExpressionContext)_localctx).ast =  new FieldAccess(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).ID!=null?((ExpressionContext)_localctx).ID.getText():null)); 
						}
						break;
					case 9:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(318);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(319);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__29 || _la==T__30) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						 ((ExpressionContext)_localctx).ast =  new Increment(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), null, ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null)); 
						}
						break;
					}
					} 
				}
				setState(325);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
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
	public static class FuncInvocationContext extends ParserRuleContext {
		public FuncInvocation ast;
		public List<Expression> params = new ArrayList<Expression>();
		public Token ID;
		public ExpressionContext e1;
		public ExpressionContext e2;
		public TerminalNode ID() { return getToken(CmmParser.ID, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public FuncInvocationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcInvocation; }
	}

	public final FuncInvocationContext funcInvocation() throws RecognitionException {
		FuncInvocationContext _localctx = new FuncInvocationContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_funcInvocation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(326);
			((FuncInvocationContext)_localctx).ID = match(ID);
			setState(327);
			match(T__2);
			setState(339);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 136342667264008L) != 0)) {
				{
				setState(328);
				((FuncInvocationContext)_localctx).e1 = expression(0);
				 _localctx.params.add(((FuncInvocationContext)_localctx).e1.ast); 
				setState(336);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__3) {
					{
					{
					setState(330);
					match(T__3);
					setState(331);
					((FuncInvocationContext)_localctx).e2 = expression(0);
					 _localctx.params.add(((FuncInvocationContext)_localctx).e2.ast); 
					}
					}
					setState(338);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(341);
			match(T__4);
			 ((FuncInvocationContext)_localctx).ast =  new FuncInvocation(((FuncInvocationContext)_localctx).ID.getLine(), ((FuncInvocationContext)_localctx).ID.getCharPositionInLine()+1, (((FuncInvocationContext)_localctx).ID!=null?((FuncInvocationContext)_localctx).ID.getText():null), _localctx.params); 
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
	public static class BlockContext extends ParserRuleContext {
		public List<Statement> ast = new ArrayList<>();
		public StatementsContext statements;
		public List<StatementsContext> statements() {
			return getRuleContexts(StatementsContext.class);
		}
		public StatementsContext statements(int i) {
			return getRuleContext(StatementsContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_block);
		int _la;
		try {
			setState(357);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__2:
			case T__14:
			case T__15:
			case T__16:
			case T__17:
			case T__18:
			case T__21:
			case T__29:
			case T__30:
			case T__41:
			case ID:
			case INT_CONSTANT:
			case CHAR_CONSTANT:
			case REAL_CONSTANT:
				enterOuterAlt(_localctx, 1);
				{
				setState(344);
				((BlockContext)_localctx).statements = statements();
				 _localctx.ast.addAll(((BlockContext)_localctx).statements.ast); 
				}
				break;
			case T__5:
				enterOuterAlt(_localctx, 2);
				{
				setState(347);
				match(T__5);
				setState(353);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 136342668279816L) != 0)) {
					{
					{
					setState(348);
					((BlockContext)_localctx).statements = statements();
					 _localctx.ast.addAll(((BlockContext)_localctx).statements.ast); 
					}
					}
					setState(355);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(356);
				match(T__6);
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
		case 4:
			return type_sempred((TypeContext)_localctx, predIndex);
		case 7:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean type_sempred(TypeContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 12);
		case 2:
			return precpred(_ctx, 11);
		case 3:
			return precpred(_ctx, 10);
		case 4:
			return precpred(_ctx, 9);
		case 5:
			return precpred(_ctx, 8);
		case 6:
			return precpred(_ctx, 5);
		case 7:
			return precpred(_ctx, 16);
		case 8:
			return precpred(_ctx, 15);
		case 9:
			return precpred(_ctx, 13);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u00011\u0168\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000"+
		"\u0018\b\u0000\n\u0000\f\u0000\u001b\t\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0005\u0001,\b\u0001\n\u0001\f\u0001/\t\u0001\u0003\u00011\b\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0005\u0001;\b\u0001\n\u0001\f\u0001>\t\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0003\u0002H\b\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0005\u0002T\b\u0002\n\u0002\f\u0002W\t\u0002"+
		"\u0003\u0002Y\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002c\b\u0002"+
		"\n\u0002\f\u0002f\t\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0003\u0002m\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003u\b\u0003\n\u0003\f\u0003"+
		"x\t\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0005\u0004\u0085\b\u0004\n\u0004\f\u0004\u0088\t\u0004\u0001\u0004\u0001"+
		"\u0004\u0005\u0004\u008c\b\u0004\n\u0004\f\u0004\u008f\t\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u0096\b\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0005\u0004\u009e\b\u0004\n\u0004\f\u0004\u00a1\t\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00a9"+
		"\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006\u00b7\b\u0006\n\u0006\f\u0006\u00ba\t\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0005\u0006\u00c5\b\u0006\n\u0006\f\u0006\u00c8"+
		"\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006\u00ee\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0003\u0007\u0113\b\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0005\u0007\u0142\b\u0007\n\u0007\f\u0007\u0145\t\u0007\u0001\b"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u014f"+
		"\b\b\n\b\f\b\u0152\t\b\u0003\b\u0154\b\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005\t\u0160\b\t\n"+
		"\t\f\t\u0163\t\t\u0001\t\u0003\t\u0166\b\t\u0001\t\u0000\u0002\b\u000e"+
		"\n\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0000\u0006\u0001\u0000"+
		"\u0015\u001b\u0001\u0000\u001e\u001f\u0001\u0000\u0017\u0019\u0001\u0000"+
		"\u0015\u0016\u0001\u0000 %\u0001\u0000&\'\u018e\u0000\u0019\u0001\u0000"+
		"\u0000\u0000\u0002 \u0001\u0000\u0000\u0000\u0004l\u0001\u0000\u0000\u0000"+
		"\u0006n\u0001\u0000\u0000\u0000\b\u0095\u0001\u0000\u0000\u0000\n\u00a8"+
		"\u0001\u0000\u0000\u0000\f\u00ed\u0001\u0000\u0000\u0000\u000e\u0112\u0001"+
		"\u0000\u0000\u0000\u0010\u0146\u0001\u0000\u0000\u0000\u0012\u0165\u0001"+
		"\u0000\u0000\u0000\u0014\u0015\u0003\u0004\u0002\u0000\u0015\u0016\u0006"+
		"\u0000\uffff\uffff\u0000\u0016\u0018\u0001\u0000\u0000\u0000\u0017\u0014"+
		"\u0001\u0000\u0000\u0000\u0018\u001b\u0001\u0000\u0000\u0000\u0019\u0017"+
		"\u0001\u0000\u0000\u0000\u0019\u001a\u0001\u0000\u0000\u0000\u001a\u001c"+
		"\u0001\u0000\u0000\u0000\u001b\u0019\u0001\u0000\u0000\u0000\u001c\u001d"+
		"\u0003\u0002\u0001\u0000\u001d\u001e\u0005\u0000\u0000\u0001\u001e\u001f"+
		"\u0006\u0000\uffff\uffff\u0000\u001f\u0001\u0001\u0000\u0000\u0000 !\u0005"+
		"\u0001\u0000\u0000!\"\u0005\u0002\u0000\u0000\"0\u0005\u0003\u0000\u0000"+
		"#$\u0003\n\u0005\u0000$%\u0005+\u0000\u0000%-\u0006\u0001\uffff\uffff"+
		"\u0000&\'\u0005\u0004\u0000\u0000\'(\u0003\n\u0005\u0000()\u0005+\u0000"+
		"\u0000)*\u0006\u0001\uffff\uffff\u0000*,\u0001\u0000\u0000\u0000+&\u0001"+
		"\u0000\u0000\u0000,/\u0001\u0000\u0000\u0000-+\u0001\u0000\u0000\u0000"+
		"-.\u0001\u0000\u0000\u0000.1\u0001\u0000\u0000\u0000/-\u0001\u0000\u0000"+
		"\u00000#\u0001\u0000\u0000\u000001\u0001\u0000\u0000\u000012\u0001\u0000"+
		"\u0000\u000023\u0005\u0005\u0000\u00003<\u0005\u0006\u0000\u000045\u0003"+
		"\u0006\u0003\u000056\u0006\u0001\uffff\uffff\u00006;\u0001\u0000\u0000"+
		"\u000078\u0003\f\u0006\u000089\u0006\u0001\uffff\uffff\u00009;\u0001\u0000"+
		"\u0000\u0000:4\u0001\u0000\u0000\u0000:7\u0001\u0000\u0000\u0000;>\u0001"+
		"\u0000\u0000\u0000<:\u0001\u0000\u0000\u0000<=\u0001\u0000\u0000\u0000"+
		"=?\u0001\u0000\u0000\u0000><\u0001\u0000\u0000\u0000?@\u0005\u0007\u0000"+
		"\u0000@A\u0006\u0001\uffff\uffff\u0000A\u0003\u0001\u0000\u0000\u0000"+
		"BC\u0003\b\u0004\u0000CD\u0006\u0002\uffff\uffff\u0000DH\u0001\u0000\u0000"+
		"\u0000EF\u0005\u0001\u0000\u0000FH\u0006\u0002\uffff\uffff\u0000GB\u0001"+
		"\u0000\u0000\u0000GE\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000"+
		"IJ\u0005+\u0000\u0000JX\u0005\u0003\u0000\u0000KL\u0003\n\u0005\u0000"+
		"LM\u0005+\u0000\u0000MU\u0006\u0002\uffff\uffff\u0000NO\u0005\u0004\u0000"+
		"\u0000OP\u0003\n\u0005\u0000PQ\u0005+\u0000\u0000QR\u0006\u0002\uffff"+
		"\uffff\u0000RT\u0001\u0000\u0000\u0000SN\u0001\u0000\u0000\u0000TW\u0001"+
		"\u0000\u0000\u0000US\u0001\u0000\u0000\u0000UV\u0001\u0000\u0000\u0000"+
		"VY\u0001\u0000\u0000\u0000WU\u0001\u0000\u0000\u0000XK\u0001\u0000\u0000"+
		"\u0000XY\u0001\u0000\u0000\u0000YZ\u0001\u0000\u0000\u0000Z[\u0005\u0005"+
		"\u0000\u0000[d\u0005\u0006\u0000\u0000\\]\u0003\u0006\u0003\u0000]^\u0006"+
		"\u0002\uffff\uffff\u0000^c\u0001\u0000\u0000\u0000_`\u0003\f\u0006\u0000"+
		"`a\u0006\u0002\uffff\uffff\u0000ac\u0001\u0000\u0000\u0000b\\\u0001\u0000"+
		"\u0000\u0000b_\u0001\u0000\u0000\u0000cf\u0001\u0000\u0000\u0000db\u0001"+
		"\u0000\u0000\u0000de\u0001\u0000\u0000\u0000eg\u0001\u0000\u0000\u0000"+
		"fd\u0001\u0000\u0000\u0000gh\u0005\u0007\u0000\u0000hm\u0006\u0002\uffff"+
		"\uffff\u0000ij\u0003\u0006\u0003\u0000jk\u0006\u0002\uffff\uffff\u0000"+
		"km\u0001\u0000\u0000\u0000lG\u0001\u0000\u0000\u0000li\u0001\u0000\u0000"+
		"\u0000m\u0005\u0001\u0000\u0000\u0000no\u0003\b\u0004\u0000op\u0005+\u0000"+
		"\u0000pv\u0006\u0003\uffff\uffff\u0000qr\u0005\u0004\u0000\u0000rs\u0005"+
		"+\u0000\u0000su\u0006\u0003\uffff\uffff\u0000tq\u0001\u0000\u0000\u0000"+
		"ux\u0001\u0000\u0000\u0000vt\u0001\u0000\u0000\u0000vw\u0001\u0000\u0000"+
		"\u0000wy\u0001\u0000\u0000\u0000xv\u0001\u0000\u0000\u0000yz\u0005\b\u0000"+
		"\u0000z\u0007\u0001\u0000\u0000\u0000{|\u0006\u0004\uffff\uffff\u0000"+
		"|}\u0005\t\u0000\u0000}\u008d\u0005\u0006\u0000\u0000~\u007f\u0003\b\u0004"+
		"\u0000\u007f\u0080\u0005+\u0000\u0000\u0080\u0086\u0006\u0004\uffff\uffff"+
		"\u0000\u0081\u0082\u0005\u0004\u0000\u0000\u0082\u0083\u0005+\u0000\u0000"+
		"\u0083\u0085\u0006\u0004\uffff\uffff\u0000\u0084\u0081\u0001\u0000\u0000"+
		"\u0000\u0085\u0088\u0001\u0000\u0000\u0000\u0086\u0084\u0001\u0000\u0000"+
		"\u0000\u0086\u0087\u0001\u0000\u0000\u0000\u0087\u0089\u0001\u0000\u0000"+
		"\u0000\u0088\u0086\u0001\u0000\u0000\u0000\u0089\u008a\u0005\b\u0000\u0000"+
		"\u008a\u008c\u0001\u0000\u0000\u0000\u008b~\u0001\u0000\u0000\u0000\u008c"+
		"\u008f\u0001\u0000\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d"+
		"\u008e\u0001\u0000\u0000\u0000\u008e\u0090\u0001\u0000\u0000\u0000\u008f"+
		"\u008d\u0001\u0000\u0000\u0000\u0090\u0091\u0005\u0007\u0000\u0000\u0091"+
		"\u0096\u0006\u0004\uffff\uffff\u0000\u0092\u0093\u0003\n\u0005\u0000\u0093"+
		"\u0094\u0006\u0004\uffff\uffff\u0000\u0094\u0096\u0001\u0000\u0000\u0000"+
		"\u0095{\u0001\u0000\u0000\u0000\u0095\u0092\u0001\u0000\u0000\u0000\u0096"+
		"\u009f\u0001\u0000\u0000\u0000\u0097\u0098\n\u0002\u0000\u0000\u0098\u0099"+
		"\u0005\n\u0000\u0000\u0099\u009a\u0003\u000e\u0007\u0000\u009a\u009b\u0005"+
		"\u000b\u0000\u0000\u009b\u009c\u0006\u0004\uffff\uffff\u0000\u009c\u009e"+
		"\u0001\u0000\u0000\u0000\u009d\u0097\u0001\u0000\u0000\u0000\u009e\u00a1"+
		"\u0001\u0000\u0000\u0000\u009f\u009d\u0001\u0000\u0000\u0000\u009f\u00a0"+
		"\u0001\u0000\u0000\u0000\u00a0\t\u0001\u0000\u0000\u0000\u00a1\u009f\u0001"+
		"\u0000\u0000\u0000\u00a2\u00a3\u0005\f\u0000\u0000\u00a3\u00a9\u0006\u0005"+
		"\uffff\uffff\u0000\u00a4\u00a5\u0005\r\u0000\u0000\u00a5\u00a9\u0006\u0005"+
		"\uffff\uffff\u0000\u00a6\u00a7\u0005\u000e\u0000\u0000\u00a7\u00a9\u0006"+
		"\u0005\uffff\uffff\u0000\u00a8\u00a2\u0001\u0000\u0000\u0000\u00a8\u00a4"+
		"\u0001\u0000\u0000\u0000\u00a8\u00a6\u0001\u0000\u0000\u0000\u00a9\u000b"+
		"\u0001\u0000\u0000\u0000\u00aa\u00ab\u0005\u000f\u0000\u0000\u00ab\u00ac"+
		"\u0003\u000e\u0007\u0000\u00ac\u00ad\u0005\b\u0000\u0000\u00ad\u00ae\u0006"+
		"\u0006\uffff\uffff\u0000\u00ae\u00ee\u0001\u0000\u0000\u0000\u00af\u00b0"+
		"\u0005\u0010\u0000\u0000\u00b0\u00b1\u0003\u000e\u0007\u0000\u00b1\u00b8"+
		"\u0006\u0006\uffff\uffff\u0000\u00b2\u00b3\u0005\u0004\u0000\u0000\u00b3"+
		"\u00b4\u0003\u000e\u0007\u0000\u00b4\u00b5\u0006\u0006\uffff\uffff\u0000"+
		"\u00b5\u00b7\u0001\u0000\u0000\u0000\u00b6\u00b2\u0001\u0000\u0000\u0000"+
		"\u00b7\u00ba\u0001\u0000\u0000\u0000\u00b8\u00b6\u0001\u0000\u0000\u0000"+
		"\u00b8\u00b9\u0001\u0000\u0000\u0000\u00b9\u00bb\u0001\u0000\u0000\u0000"+
		"\u00ba\u00b8\u0001\u0000\u0000\u0000\u00bb\u00bc\u0005\b\u0000\u0000\u00bc"+
		"\u00ee\u0001\u0000\u0000\u0000\u00bd\u00be\u0005\u0011\u0000\u0000\u00be"+
		"\u00bf\u0003\u000e\u0007\u0000\u00bf\u00c6\u0006\u0006\uffff\uffff\u0000"+
		"\u00c0\u00c1\u0005\u0004\u0000\u0000\u00c1\u00c2\u0003\u000e\u0007\u0000"+
		"\u00c2\u00c3\u0006\u0006\uffff\uffff\u0000\u00c3\u00c5\u0001\u0000\u0000"+
		"\u0000\u00c4\u00c0\u0001\u0000\u0000\u0000\u00c5\u00c8\u0001\u0000\u0000"+
		"\u0000\u00c6\u00c4\u0001\u0000\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000"+
		"\u0000\u00c7\u00c9\u0001\u0000\u0000\u0000\u00c8\u00c6\u0001\u0000\u0000"+
		"\u0000\u00c9\u00ca\u0005\b\u0000\u0000\u00ca\u00ee\u0001\u0000\u0000\u0000"+
		"\u00cb\u00cc\u0005\u0012\u0000\u0000\u00cc\u00cd\u0005\u0003\u0000\u0000"+
		"\u00cd\u00ce\u0003\u000e\u0007\u0000\u00ce\u00cf\u0005\u0005\u0000\u0000"+
		"\u00cf\u00d0\u0003\u0012\t\u0000\u00d0\u00d1\u0006\u0006\uffff\uffff\u0000"+
		"\u00d1\u00ee\u0001\u0000\u0000\u0000\u00d2\u00d3\u0005\u0013\u0000\u0000"+
		"\u00d3\u00d4\u0005\u0003\u0000\u0000\u00d4\u00d5\u0003\u000e\u0007\u0000"+
		"\u00d5\u00d6\u0005\u0005\u0000\u0000\u00d6\u00d7\u0003\u0012\t\u0000\u00d7"+
		"\u00d8\u0006\u0006\uffff\uffff\u0000\u00d8\u00ee\u0001\u0000\u0000\u0000"+
		"\u00d9\u00da\u0005\u0013\u0000\u0000\u00da\u00db\u0005\u0003\u0000\u0000"+
		"\u00db\u00dc\u0003\u000e\u0007\u0000\u00dc\u00dd\u0005\u0005\u0000\u0000"+
		"\u00dd\u00de\u0003\u0012\t\u0000\u00de\u00df\u0005\u0014\u0000\u0000\u00df"+
		"\u00e0\u0003\u0012\t\u0000\u00e0\u00e1\u0006\u0006\uffff\uffff\u0000\u00e1"+
		"\u00ee\u0001\u0000\u0000\u0000\u00e2\u00e3\u0003\u000e\u0007\u0000\u00e3"+
		"\u00e4\u0007\u0000\u0000\u0000\u00e4\u00e5\u0005\u001c\u0000\u0000\u00e5"+
		"\u00e6\u0003\u000e\u0007\u0000\u00e6\u00e7\u0005\b\u0000\u0000\u00e7\u00e8"+
		"\u0006\u0006\uffff\uffff\u0000\u00e8\u00ee\u0001\u0000\u0000\u0000\u00e9"+
		"\u00ea\u0003\u000e\u0007\u0000\u00ea\u00eb\u0005\b\u0000\u0000\u00eb\u00ec"+
		"\u0006\u0006\uffff\uffff\u0000\u00ec\u00ee\u0001\u0000\u0000\u0000\u00ed"+
		"\u00aa\u0001\u0000\u0000\u0000\u00ed\u00af\u0001\u0000\u0000\u0000\u00ed"+
		"\u00bd\u0001\u0000\u0000\u0000\u00ed\u00cb\u0001\u0000\u0000\u0000\u00ed"+
		"\u00d2\u0001\u0000\u0000\u0000\u00ed\u00d9\u0001\u0000\u0000\u0000\u00ed"+
		"\u00e2\u0001\u0000\u0000\u0000\u00ed\u00e9\u0001\u0000\u0000\u0000\u00ee"+
		"\r\u0001\u0000\u0000\u0000\u00ef\u00f0\u0006\u0007\uffff\uffff\u0000\u00f0"+
		"\u00f1\u0005\u0003\u0000\u0000\u00f1\u00f2\u0003\u000e\u0007\u0000\u00f2"+
		"\u00f3\u0005\u0005\u0000\u0000\u00f3\u00f4\u0006\u0007\uffff\uffff\u0000"+
		"\u00f4\u0113\u0001\u0000\u0000\u0000\u00f5\u00f6\u0005\u0003\u0000\u0000"+
		"\u00f6\u00f7\u0003\n\u0005\u0000\u00f7\u00f8\u0005\u0005\u0000\u0000\u00f8"+
		"\u00f9\u0003\u000e\u0007\u0012\u00f9\u00fa\u0006\u0007\uffff\uffff\u0000"+
		"\u00fa\u0113\u0001\u0000\u0000\u0000\u00fb\u00fc\u0003\u0010\b\u0000\u00fc"+
		"\u00fd\u0006\u0007\uffff\uffff\u0000\u00fd\u0113\u0001\u0000\u0000\u0000"+
		"\u00fe\u00ff\u0007\u0001\u0000\u0000\u00ff\u0100\u0003\u000e\u0007\u000e"+
		"\u0100\u0101\u0006\u0007\uffff\uffff\u0000\u0101\u0113\u0001\u0000\u0000"+
		"\u0000\u0102\u0103\u0005\u0016\u0000\u0000\u0103\u0104\u0003\u000e\u0007"+
		"\u0007\u0104\u0105\u0006\u0007\uffff\uffff\u0000\u0105\u0113\u0001\u0000"+
		"\u0000\u0000\u0106\u0107\u0005*\u0000\u0000\u0107\u0108\u0003\u000e\u0007"+
		"\u0006\u0108\u0109\u0006\u0007\uffff\uffff\u0000\u0109\u0113\u0001\u0000"+
		"\u0000\u0000\u010a\u010b\u0005+\u0000\u0000\u010b\u0113\u0006\u0007\uffff"+
		"\uffff\u0000\u010c\u010d\u0005,\u0000\u0000\u010d\u0113\u0006\u0007\uffff"+
		"\uffff\u0000\u010e\u010f\u0005.\u0000\u0000\u010f\u0113\u0006\u0007\uffff"+
		"\uffff\u0000\u0110\u0111\u0005-\u0000\u0000\u0111\u0113\u0006\u0007\uffff"+
		"\uffff\u0000\u0112\u00ef\u0001\u0000\u0000\u0000\u0112\u00f5\u0001\u0000"+
		"\u0000\u0000\u0112\u00fb\u0001\u0000\u0000\u0000\u0112\u00fe\u0001\u0000"+
		"\u0000\u0000\u0112\u0102\u0001\u0000\u0000\u0000\u0112\u0106\u0001\u0000"+
		"\u0000\u0000\u0112\u010a\u0001\u0000\u0000\u0000\u0112\u010c\u0001\u0000"+
		"\u0000\u0000\u0112\u010e\u0001\u0000\u0000\u0000\u0112\u0110\u0001\u0000"+
		"\u0000\u0000\u0113\u0143\u0001\u0000\u0000\u0000\u0114\u0115\n\f\u0000"+
		"\u0000\u0115\u0116\u0007\u0002\u0000\u0000\u0116\u0117\u0003\u000e\u0007"+
		"\r\u0117\u0118\u0006\u0007\uffff\uffff\u0000\u0118\u0142\u0001\u0000\u0000"+
		"\u0000\u0119\u011a\n\u000b\u0000\u0000\u011a\u011b\u0007\u0003\u0000\u0000"+
		"\u011b\u011c\u0003\u000e\u0007\f\u011c\u011d\u0006\u0007\uffff\uffff\u0000"+
		"\u011d\u0142\u0001\u0000\u0000\u0000\u011e\u011f\n\n\u0000\u0000\u011f"+
		"\u0120\u0007\u0004\u0000\u0000\u0120\u0121\u0003\u000e\u0007\u000b\u0121"+
		"\u0122\u0006\u0007\uffff\uffff\u0000\u0122\u0142\u0001\u0000\u0000\u0000"+
		"\u0123\u0124\n\t\u0000\u0000\u0124\u0125\u0007\u0005\u0000\u0000\u0125"+
		"\u0126\u0003\u000e\u0007\n\u0126\u0127\u0006\u0007\uffff\uffff\u0000\u0127"+
		"\u0142\u0001\u0000\u0000\u0000\u0128\u0129\n\b\u0000\u0000\u0129\u012a"+
		"\u0005(\u0000\u0000\u012a\u012b\u0003\u000e\u0007\u0000\u012b\u012c\u0005"+
		")\u0000\u0000\u012c\u012d\u0003\u000e\u0007\b\u012d\u012e\u0006\u0007"+
		"\uffff\uffff\u0000\u012e\u0142\u0001\u0000\u0000\u0000\u012f\u0130\n\u0005"+
		"\u0000\u0000\u0130\u0131\u0005\u001c\u0000\u0000\u0131\u0132\u0003\u000e"+
		"\u0007\u0005\u0132\u0133\u0006\u0007\uffff\uffff\u0000\u0133\u0142\u0001"+
		"\u0000\u0000\u0000\u0134\u0135\n\u0010\u0000\u0000\u0135\u0136\u0005\n"+
		"\u0000\u0000\u0136\u0137\u0003\u000e\u0007\u0000\u0137\u0138\u0005\u000b"+
		"\u0000\u0000\u0138\u0139\u0006\u0007\uffff\uffff\u0000\u0139\u0142\u0001"+
		"\u0000\u0000\u0000\u013a\u013b\n\u000f\u0000\u0000\u013b\u013c\u0005\u001d"+
		"\u0000\u0000\u013c\u013d\u0005+\u0000\u0000\u013d\u0142\u0006\u0007\uffff"+
		"\uffff\u0000\u013e\u013f\n\r\u0000\u0000\u013f\u0140\u0007\u0001\u0000"+
		"\u0000\u0140\u0142\u0006\u0007\uffff\uffff\u0000\u0141\u0114\u0001\u0000"+
		"\u0000\u0000\u0141\u0119\u0001\u0000\u0000\u0000\u0141\u011e\u0001\u0000"+
		"\u0000\u0000\u0141\u0123\u0001\u0000\u0000\u0000\u0141\u0128\u0001\u0000"+
		"\u0000\u0000\u0141\u012f\u0001\u0000\u0000\u0000\u0141\u0134\u0001\u0000"+
		"\u0000\u0000\u0141\u013a\u0001\u0000\u0000\u0000\u0141\u013e\u0001\u0000"+
		"\u0000\u0000\u0142\u0145\u0001\u0000\u0000\u0000\u0143\u0141\u0001\u0000"+
		"\u0000\u0000\u0143\u0144\u0001\u0000\u0000\u0000\u0144\u000f\u0001\u0000"+
		"\u0000\u0000\u0145\u0143\u0001\u0000\u0000\u0000\u0146\u0147\u0005+\u0000"+
		"\u0000\u0147\u0153\u0005\u0003\u0000\u0000\u0148\u0149\u0003\u000e\u0007"+
		"\u0000\u0149\u0150\u0006\b\uffff\uffff\u0000\u014a\u014b\u0005\u0004\u0000"+
		"\u0000\u014b\u014c\u0003\u000e\u0007\u0000\u014c\u014d\u0006\b\uffff\uffff"+
		"\u0000\u014d\u014f\u0001\u0000\u0000\u0000\u014e\u014a\u0001\u0000\u0000"+
		"\u0000\u014f\u0152\u0001\u0000\u0000\u0000\u0150\u014e\u0001\u0000\u0000"+
		"\u0000\u0150\u0151\u0001\u0000\u0000\u0000\u0151\u0154\u0001\u0000\u0000"+
		"\u0000\u0152\u0150\u0001\u0000\u0000\u0000\u0153\u0148\u0001\u0000\u0000"+
		"\u0000\u0153\u0154\u0001\u0000\u0000\u0000\u0154\u0155\u0001\u0000\u0000"+
		"\u0000\u0155\u0156\u0005\u0005\u0000\u0000\u0156\u0157\u0006\b\uffff\uffff"+
		"\u0000\u0157\u0011\u0001\u0000\u0000\u0000\u0158\u0159\u0003\f\u0006\u0000"+
		"\u0159\u015a\u0006\t\uffff\uffff\u0000\u015a\u0166\u0001\u0000\u0000\u0000"+
		"\u015b\u0161\u0005\u0006\u0000\u0000\u015c\u015d\u0003\f\u0006\u0000\u015d"+
		"\u015e\u0006\t\uffff\uffff\u0000\u015e\u0160\u0001\u0000\u0000\u0000\u015f"+
		"\u015c\u0001\u0000\u0000\u0000\u0160\u0163\u0001\u0000\u0000\u0000\u0161"+
		"\u015f\u0001\u0000\u0000\u0000\u0161\u0162\u0001\u0000\u0000\u0000\u0162"+
		"\u0164\u0001\u0000\u0000\u0000\u0163\u0161\u0001\u0000\u0000\u0000\u0164"+
		"\u0166\u0005\u0007\u0000\u0000\u0165\u0158\u0001\u0000\u0000\u0000\u0165"+
		"\u015b\u0001\u0000\u0000\u0000\u0166\u0013\u0001\u0000\u0000\u0000\u001b"+
		"\u0019-0:<GUXbdlv\u0086\u008d\u0095\u009f\u00a8\u00b8\u00c6\u00ed\u0112"+
		"\u0141\u0143\u0150\u0153\u0161\u0165";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}