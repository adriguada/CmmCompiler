// Generated from D:/Workspaces/DLP/CmmCompiler/src/parser/Cmm.g4 by ANTLR 4.13.2
package parser;

    import ast.*;
    import ast.definitions.*;
    import ast.statements.*;
    import ast.expressions.*;
    import ast.types.*;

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
		T__31=32, T__32=33, T__33=34, T__34=35, MAIN=36, ID=37, INT_CONSTANT=38, 
		CHAR_CONSTANT=39, REAL_CONSTANT=40, WHITE_SPACE=41, LINE_COMMENT=42, BLOCK_COMMENT=43;
	public static final int
		RULE_program = 0, RULE_definitions = 1, RULE_varDefinitions = 2, RULE_type = 3, 
		RULE_builtin = 4, RULE_statements = 5, RULE_expression = 6, RULE_funcInvocation = 7, 
		RULE_block = 8;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "definitions", "varDefinitions", "type", "builtin", "statements", 
			"expression", "funcInvocation", "block"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'void'", "'('", "','", "')'", "'{'", "'}'", "';'", "'struct'", 
			"'['", "']'", "'char'", "'int'", "'double'", "'return'", "'read'", "'write'", 
			"'while'", "'if'", "'else'", "'='", "'.'", "'*'", "'/'", "'%'", "'+'", 
			"'-'", "'>'", "'<'", "'=='", "'<='", "'>='", "'!='", "'||'", "'&&'", 
			"'!'", "'main'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			"MAIN", "ID", "INT_CONSTANT", "CHAR_CONSTANT", "REAL_CONSTANT", "WHITE_SPACE", 
			"LINE_COMMENT", "BLOCK_COMMENT"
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
		public List<VarDefinition> params = new ArrayList<>();
		public List<Statement> stmts = new ArrayList<>();
		public List<VarDefinition> vars = new ArrayList<>();
		public List<Definition> defs = new ArrayList<>();
		public DefinitionsContext def;
		public Token id;
		public BuiltinContext bi1;
		public Token id1;
		public BuiltinContext bi2;
		public Token id2;
		public VarDefinitionsContext vd;
		public StatementsContext st;
		public TerminalNode EOF() { return getToken(CmmParser.EOF, 0); }
		public TerminalNode MAIN() { return getToken(CmmParser.MAIN, 0); }
		public List<DefinitionsContext> definitions() {
			return getRuleContexts(DefinitionsContext.class);
		}
		public DefinitionsContext definitions(int i) {
			return getRuleContext(DefinitionsContext.class,i);
		}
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
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(23);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(18);
					((ProgramContext)_localctx).def = definitions();
					_localctx.defs.addAll(((ProgramContext)_localctx).def.ast); 
					}
					} 
				}
				setState(25);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			setState(26);
			match(T__0);
			setState(27);
			((ProgramContext)_localctx).id = match(MAIN);
			setState(28);
			match(T__1);
			setState(42);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 14336L) != 0)) {
				{
				setState(29);
				((ProgramContext)_localctx).bi1 = builtin();
				setState(30);
				((ProgramContext)_localctx).id1 = match(ID);
				 _localctx.params.add(new VarDefinition(((ProgramContext)_localctx).id1.getLine(), ((ProgramContext)_localctx).id1.getCharPositionInLine()+1, ((ProgramContext)_localctx).bi1.ast, (((ProgramContext)_localctx).id1!=null?((ProgramContext)_localctx).id1.getText():null))); 
				setState(39);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__2) {
					{
					{
					setState(32);
					match(T__2);
					setState(33);
					((ProgramContext)_localctx).bi2 = builtin();
					setState(34);
					((ProgramContext)_localctx).id2 = match(ID);
					 _localctx.params.add(new VarDefinition(((ProgramContext)_localctx).id2.getLine(), ((ProgramContext)_localctx).id2.getCharPositionInLine()+1, ((ProgramContext)_localctx).bi2.ast, (((ProgramContext)_localctx).id2!=null?((ProgramContext)_localctx).id2.getText():null))); 
					}
					}
					setState(41);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(44);
			match(T__3);
			setState(45);
			match(T__4);
			setState(54);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2096011671812L) != 0)) {
				{
				setState(52);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__7:
				case T__10:
				case T__11:
				case T__12:
					{
					setState(46);
					((ProgramContext)_localctx).vd = varDefinitions();
					 _localctx.vars.addAll(((ProgramContext)_localctx).vd.ast); 
					}
					break;
				case T__1:
				case T__13:
				case T__14:
				case T__15:
				case T__16:
				case T__17:
				case T__25:
				case T__34:
				case ID:
				case INT_CONSTANT:
				case CHAR_CONSTANT:
				case REAL_CONSTANT:
					{
					setState(49);
					((ProgramContext)_localctx).st = statements();
					 _localctx.stmts.addAll(((ProgramContext)_localctx).st.ast); 
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(56);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(57);
			match(T__5);
			setState(58);
			match(EOF);
			 ((ProgramContext)_localctx).ast =  new Program(new FuncDefinition(((ProgramContext)_localctx).id.getLine(), ((ProgramContext)_localctx).id.getCharPositionInLine()+1, new VoidType(), (((ProgramContext)_localctx).id!=null?((ProgramContext)_localctx).id.getText():null), _localctx.params, _localctx.stmts, _localctx.vars), _localctx.defs); 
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
		enterRule(_localctx, 2, RULE_definitions);
		int _la;
		try {
			setState(103);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(66);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case T__7:
				case T__10:
				case T__11:
				case T__12:
					{
					setState(61);
					((DefinitionsContext)_localctx).type = type(0);
					 ((DefinitionsContext)_localctx).returnType =  ((DefinitionsContext)_localctx).type.ast; 
					}
					break;
				case T__0:
					{
					setState(64);
					match(T__0);
					 ((DefinitionsContext)_localctx).returnType =  new VoidType(); 
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(68);
				((DefinitionsContext)_localctx).id = match(ID);
				setState(69);
				match(T__1);
				setState(83);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 14336L) != 0)) {
					{
					setState(70);
					((DefinitionsContext)_localctx).bi1 = builtin();
					setState(71);
					((DefinitionsContext)_localctx).id1 = match(ID);
					 _localctx.params.add(new VarDefinition(((DefinitionsContext)_localctx).id1.getLine(), ((DefinitionsContext)_localctx).id1.getCharPositionInLine()+1, ((DefinitionsContext)_localctx).bi1.ast, (((DefinitionsContext)_localctx).id1!=null?((DefinitionsContext)_localctx).id1.getText():null))); 
					setState(80);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__2) {
						{
						{
						setState(73);
						match(T__2);
						setState(74);
						((DefinitionsContext)_localctx).bi2 = builtin();
						setState(75);
						((DefinitionsContext)_localctx).id2 = match(ID);
						 _localctx.params.add(new VarDefinition(((DefinitionsContext)_localctx).id2.getLine(), ((DefinitionsContext)_localctx).id2.getCharPositionInLine()+1, ((DefinitionsContext)_localctx).bi2.ast, (((DefinitionsContext)_localctx).id2!=null?((DefinitionsContext)_localctx).id2.getText():null))); 
						}
						}
						setState(82);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(85);
				match(T__3);
				setState(86);
				match(T__4);
				setState(95);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2096011671812L) != 0)) {
					{
					setState(93);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case T__7:
					case T__10:
					case T__11:
					case T__12:
						{
						setState(87);
						((DefinitionsContext)_localctx).vd = varDefinitions();
						 _localctx.vars.addAll(((DefinitionsContext)_localctx).vd.ast); 
						}
						break;
					case T__1:
					case T__13:
					case T__14:
					case T__15:
					case T__16:
					case T__17:
					case T__25:
					case T__34:
					case ID:
					case INT_CONSTANT:
					case CHAR_CONSTANT:
					case REAL_CONSTANT:
						{
						setState(90);
						((DefinitionsContext)_localctx).st = statements();
						 _localctx.stmts.addAll(((DefinitionsContext)_localctx).st.ast); 
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					setState(97);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(98);
				match(T__5);
				 _localctx.ast.add(new FuncDefinition(((DefinitionsContext)_localctx).id.getLine(), ((DefinitionsContext)_localctx).id.getCharPositionInLine()+1, _localctx.returnType, (((DefinitionsContext)_localctx).id!=null?((DefinitionsContext)_localctx).id.getText():null), _localctx.params, _localctx.stmts, _localctx.vars)); 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(100);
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
		enterRule(_localctx, 4, RULE_varDefinitions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(105);
			((VarDefinitionsContext)_localctx).type = type(0);
			setState(106);
			((VarDefinitionsContext)_localctx).id1 = match(ID);
			 _localctx.ast.add(new VarDefinition(((VarDefinitionsContext)_localctx).id1.getLine(), ((VarDefinitionsContext)_localctx).id1.getCharPositionInLine()+1, ((VarDefinitionsContext)_localctx).type.ast, (((VarDefinitionsContext)_localctx).id1!=null?((VarDefinitionsContext)_localctx).id1.getText():null))); 
			setState(113);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__2) {
				{
				{
				setState(108);
				match(T__2);
				setState(109);
				((VarDefinitionsContext)_localctx).id2 = match(ID);
				 _localctx.ast.add(new VarDefinition(((VarDefinitionsContext)_localctx).id2.getLine(), ((VarDefinitionsContext)_localctx).id2.getCharPositionInLine()+1, ((VarDefinitionsContext)_localctx).type.ast, (((VarDefinitionsContext)_localctx).id2!=null?((VarDefinitionsContext)_localctx).id2.getText():null))); 
				}
				}
				setState(115);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(116);
			match(T__6);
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
		int _startState = 6;
		enterRecursionRule(_localctx, 6, RULE_type, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__7:
				{
				setState(119);
				match(T__7);
				setState(120);
				match(T__4);
				setState(136);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 14592L) != 0)) {
					{
					{
					setState(121);
					((TypeContext)_localctx).type = type(0);
					setState(122);
					((TypeContext)_localctx).id1 = match(ID);

					                                    ((TypeContext)_localctx).rfield =  new RecordField(((TypeContext)_localctx).id1.getLine(), ((TypeContext)_localctx).id1.getCharPositionInLine()+1, ((TypeContext)_localctx).type.ast, (((TypeContext)_localctx).id1!=null?((TypeContext)_localctx).id1.getText():null));
					                                    if (_localctx.fields.contains(_localctx.rfield))
					                                        new ErrorType(((TypeContext)_localctx).id1.getLine(), ((TypeContext)_localctx).id1.getCharPositionInLine()+1, ("Field '" + (((TypeContext)_localctx).id1!=null?((TypeContext)_localctx).id1.getText():null) + "' has already been defined in this record"));
					                                    else
					                                        _localctx.fields.add(_localctx.rfield);
					                                
					setState(129);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==T__2) {
						{
						{
						setState(124);
						match(T__2);
						setState(125);
						((TypeContext)_localctx).id2 = match(ID);

						                        ((TypeContext)_localctx).rfield =  new RecordField(((TypeContext)_localctx).id2.getLine(), ((TypeContext)_localctx).id2.getCharPositionInLine()+1, ((TypeContext)_localctx).type.ast, (((TypeContext)_localctx).id2!=null?((TypeContext)_localctx).id2.getText():null));
						                        if (_localctx.fields.contains(_localctx.rfield))
						                            new ErrorType(((TypeContext)_localctx).id2.getLine(), ((TypeContext)_localctx).id2.getCharPositionInLine()+1, ("Field '" + (((TypeContext)_localctx).id2!=null?((TypeContext)_localctx).id2.getText():null) + "' has already been defined in this record"));
						                        else
						                            _localctx.fields.add(_localctx.rfield);
						                  
						}
						}
						setState(131);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(132);
					match(T__6);
					}
					}
					setState(138);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(139);
				match(T__5);
				 ((TypeContext)_localctx).ast =  new RecordType(_localctx.fields); 
				}
				break;
			case T__10:
			case T__11:
			case T__12:
				{
				setState(141);
				((TypeContext)_localctx).builtin = builtin();
				 ((TypeContext)_localctx).ast =  ((TypeContext)_localctx).builtin.ast; 
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(154);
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
					setState(146);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(147);
					match(T__8);
					setState(148);
					((TypeContext)_localctx).e1 = expression(0);
					setState(149);
					match(T__9);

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
				setState(156);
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
		enterRule(_localctx, 8, RULE_builtin);
		try {
			setState(163);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__10:
				enterOuterAlt(_localctx, 1);
				{
				setState(157);
				match(T__10);
				 ((BuiltinContext)_localctx).ast =  CharType.getInstance(); 
				}
				break;
			case T__11:
				enterOuterAlt(_localctx, 2);
				{
				setState(159);
				match(T__11);
				 ((BuiltinContext)_localctx).ast =  IntType.getInstance(); 
				}
				break;
			case T__12:
				enterOuterAlt(_localctx, 3);
				{
				setState(161);
				match(T__12);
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
		public FuncInvocationContext funcInvocation;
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
		public FuncInvocationContext funcInvocation() {
			return getRuleContext(FuncInvocationContext.class,0);
		}
		public StatementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statements; }
	}

	public final StatementsContext statements() throws RecognitionException {
		StatementsContext _localctx = new StatementsContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_statements);
		int _la;
		try {
			setState(231);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(165);
				((StatementsContext)_localctx).stmt = match(T__13);
				setState(166);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(167);
				match(T__6);
				 _localctx.ast.add(new Return(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast)); 
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(170);
				((StatementsContext)_localctx).stmt = match(T__14);
				setState(171);
				((StatementsContext)_localctx).e1 = expression(0);
				 _localctx.ast.add(new Read(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast)); 
				setState(179);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__2) {
					{
					{
					setState(173);
					match(T__2);
					setState(174);
					((StatementsContext)_localctx).e2 = expression(0);
					 _localctx.ast.add(new Read(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e2.ast)); 
					}
					}
					setState(181);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(182);
				match(T__6);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(184);
				((StatementsContext)_localctx).stmt = match(T__15);
				setState(185);
				((StatementsContext)_localctx).e1 = expression(0);
				 _localctx.ast.add(new Write(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast)); 
				setState(193);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__2) {
					{
					{
					setState(187);
					match(T__2);
					setState(188);
					((StatementsContext)_localctx).e2 = expression(0);
					 _localctx.ast.add(new Write(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e2.ast)); 
					}
					}
					setState(195);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(196);
				match(T__6);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(198);
				((StatementsContext)_localctx).stmt = match(T__16);
				setState(199);
				match(T__1);
				setState(200);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(201);
				match(T__3);
				setState(202);
				((StatementsContext)_localctx).block = block();
				 _localctx.ast.add(new While(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast, ((StatementsContext)_localctx).block.ast)); 
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(205);
				((StatementsContext)_localctx).stmt = match(T__17);
				setState(206);
				match(T__1);
				setState(207);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(208);
				match(T__3);
				setState(209);
				((StatementsContext)_localctx).b1 = block();
				 _localctx.ast.add(new IfElse(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast, ((StatementsContext)_localctx).b1.ast)); 
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(212);
				((StatementsContext)_localctx).stmt = match(T__17);
				setState(213);
				match(T__1);
				setState(214);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(215);
				match(T__3);
				setState(216);
				((StatementsContext)_localctx).b1 = block();
				setState(217);
				match(T__18);
				setState(218);
				((StatementsContext)_localctx).b2 = block();
				 _localctx.ast.add(new IfElse(((StatementsContext)_localctx).stmt.getLine(), ((StatementsContext)_localctx).stmt.getCharPositionInLine()+1, ((StatementsContext)_localctx).e1.ast, ((StatementsContext)_localctx).b1.ast, ((StatementsContext)_localctx).b2.ast)); 
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(221);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(222);
				match(T__19);
				setState(223);
				((StatementsContext)_localctx).e2 = expression(0);
				setState(224);
				match(T__6);
				 _localctx.ast.add(new Assignment(((StatementsContext)_localctx).e1.ast.getLine(), ((StatementsContext)_localctx).e1.ast.getColumn(), ((StatementsContext)_localctx).e1.ast, ((StatementsContext)_localctx).e2.ast)); 
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(227);
				((StatementsContext)_localctx).funcInvocation = funcInvocation();
				setState(228);
				match(T__6);
				 _localctx.ast.add(((StatementsContext)_localctx).funcInvocation.ast); 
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
		public Token ID;
		public Token i1;
		public Token r1;
		public Token c1;
		public Token op;
		public ExpressionContext e2;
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
		int _startState = 12;
		enterRecursionRule(_localctx, 12, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(264);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
			case 1:
				{
				setState(234);
				match(T__1);
				setState(235);
				((ExpressionContext)_localctx).e1 = expression(0);
				setState(236);
				match(T__3);
				 ((ExpressionContext)_localctx).ast =  ((ExpressionContext)_localctx).e1.ast; 
				}
				break;
			case 2:
				{
				setState(239);
				match(T__1);
				setState(240);
				((ExpressionContext)_localctx).bi = builtin();
				setState(241);
				match(T__3);
				setState(242);
				((ExpressionContext)_localctx).e1 = expression(14);
				 ((ExpressionContext)_localctx).ast =  new Cast(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).bi.ast, ((ExpressionContext)_localctx).e1.ast); 
				}
				break;
			case 3:
				{
				setState(245);
				((ExpressionContext)_localctx).funcInvocation = funcInvocation();
				 ((ExpressionContext)_localctx).ast =  ((ExpressionContext)_localctx).funcInvocation.ast; 
				}
				break;
			case 4:
				{
				setState(248);
				match(T__25);
				setState(249);
				((ExpressionContext)_localctx).e1 = expression(6);
				 ((ExpressionContext)_localctx).ast =  new UnaryMinus(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast); 
				}
				break;
			case 5:
				{
				setState(252);
				match(T__34);
				setState(253);
				((ExpressionContext)_localctx).e1 = expression(5);
				 ((ExpressionContext)_localctx).ast =  new Negation(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast); 
				}
				break;
			case 6:
				{
				setState(256);
				((ExpressionContext)_localctx).ID = match(ID);
				 ((ExpressionContext)_localctx).ast =  new Variable(((ExpressionContext)_localctx).ID.getLine(), ((ExpressionContext)_localctx).ID.getCharPositionInLine()+1, (((ExpressionContext)_localctx).ID!=null?((ExpressionContext)_localctx).ID.getText():null)); 
				}
				break;
			case 7:
				{
				setState(258);
				((ExpressionContext)_localctx).i1 = match(INT_CONSTANT);
				 ((ExpressionContext)_localctx).ast =  new IntLiteral(((ExpressionContext)_localctx).i1.getLine(), ((ExpressionContext)_localctx).i1.getCharPositionInLine()+1, LexerHelper.lexemeToInt((((ExpressionContext)_localctx).i1!=null?((ExpressionContext)_localctx).i1.getText():null))); 
				}
				break;
			case 8:
				{
				setState(260);
				((ExpressionContext)_localctx).r1 = match(REAL_CONSTANT);
				 ((ExpressionContext)_localctx).ast =  new DoubleLiteral(((ExpressionContext)_localctx).r1.getLine(), ((ExpressionContext)_localctx).r1.getCharPositionInLine()+1, LexerHelper.lexemeToDouble((((ExpressionContext)_localctx).r1!=null?((ExpressionContext)_localctx).r1.getText():null))); 
				}
				break;
			case 9:
				{
				setState(262);
				((ExpressionContext)_localctx).c1 = match(CHAR_CONSTANT);
				 ((ExpressionContext)_localctx).ast =  new CharLiteral(((ExpressionContext)_localctx).c1.getLine(), ((ExpressionContext)_localctx).c1.getCharPositionInLine()+1, LexerHelper.lexemeToChar((((ExpressionContext)_localctx).c1!=null?((ExpressionContext)_localctx).c1.getText():null))); 
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(298);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(296);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(266);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(267);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 29360128L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(268);
						((ExpressionContext)_localctx).e2 = expression(11);
						 ((ExpressionContext)_localctx).ast =  new Arithmetic(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(271);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(272);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__24 || _la==T__25) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(273);
						((ExpressionContext)_localctx).e2 = expression(10);
						 ((ExpressionContext)_localctx).ast =  new Arithmetic(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(276);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(277);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 8455716864L) != 0)) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(278);
						((ExpressionContext)_localctx).e2 = expression(9);
						 ((ExpressionContext)_localctx).ast =  new Comparison(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(281);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(282);
						((ExpressionContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__32 || _la==T__33) ) {
							((ExpressionContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(283);
						((ExpressionContext)_localctx).e2 = expression(8);
						 ((ExpressionContext)_localctx).ast =  new Logical(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).op!=null?((ExpressionContext)_localctx).op.getText():null), ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(286);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(287);
						match(T__8);
						setState(288);
						((ExpressionContext)_localctx).e2 = expression(0);
						setState(289);
						match(T__9);
						 ((ExpressionContext)_localctx).ast =  new Indexing(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast); 
						}
						break;
					case 6:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(292);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(293);
						match(T__20);
						setState(294);
						((ExpressionContext)_localctx).ID = match(ID);
						 ((ExpressionContext)_localctx).ast =  new FieldAccess(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).ID!=null?((ExpressionContext)_localctx).ID.getText():null)); 
						}
						break;
					}
					} 
				}
				setState(300);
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
		enterRule(_localctx, 14, RULE_funcInvocation);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(301);
			((FuncInvocationContext)_localctx).ID = match(ID);
			setState(302);
			match(T__1);
			setState(314);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2096011149316L) != 0)) {
				{
				setState(303);
				((FuncInvocationContext)_localctx).e1 = expression(0);
				 _localctx.params.add(((FuncInvocationContext)_localctx).e1.ast); 
				setState(311);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__2) {
					{
					{
					setState(305);
					match(T__2);
					setState(306);
					((FuncInvocationContext)_localctx).e2 = expression(0);
					 _localctx.params.add(((FuncInvocationContext)_localctx).e2.ast); 
					}
					}
					setState(313);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(316);
			match(T__3);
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
		enterRule(_localctx, 16, RULE_block);
		int _la;
		try {
			setState(332);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__1:
			case T__13:
			case T__14:
			case T__15:
			case T__16:
			case T__17:
			case T__25:
			case T__34:
			case ID:
			case INT_CONSTANT:
			case CHAR_CONSTANT:
			case REAL_CONSTANT:
				enterOuterAlt(_localctx, 1);
				{
				setState(319);
				((BlockContext)_localctx).statements = statements();
				 _localctx.ast.addAll(((BlockContext)_localctx).statements.ast); 
				}
				break;
			case T__4:
				enterOuterAlt(_localctx, 2);
				{
				setState(322);
				match(T__4);
				setState(328);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2096011657220L) != 0)) {
					{
					{
					setState(323);
					((BlockContext)_localctx).statements = statements();
					 _localctx.ast.addAll(((BlockContext)_localctx).statements.ast); 
					}
					}
					setState(330);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(331);
				match(T__5);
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
		case 3:
			return type_sempred((TypeContext)_localctx, predIndex);
		case 6:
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
			return precpred(_ctx, 10);
		case 2:
			return precpred(_ctx, 9);
		case 3:
			return precpred(_ctx, 8);
		case 4:
			return precpred(_ctx, 7);
		case 5:
			return precpred(_ctx, 12);
		case 6:
			return precpred(_ctx, 11);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001+\u014f\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000\u0016\b\u0000"+
		"\n\u0000\f\u0000\u0019\t\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0005\u0000&\b\u0000\n\u0000\f\u0000)\t\u0000\u0003"+
		"\u0000+\b\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u00005\b\u0000\n\u0000"+
		"\f\u00008\t\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001C\b"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001O\b"+
		"\u0001\n\u0001\f\u0001R\t\u0001\u0003\u0001T\b\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0005\u0001^\b\u0001\n\u0001\f\u0001a\t\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001h\b\u0001\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005"+
		"\u0002p\b\u0002\n\u0002\f\u0002s\t\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0005\u0003\u0080\b\u0003\n\u0003\f\u0003"+
		"\u0083\t\u0003\u0001\u0003\u0001\u0003\u0005\u0003\u0087\b\u0003\n\u0003"+
		"\f\u0003\u008a\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0003\u0003\u0091\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003\u0099\b\u0003\n\u0003"+
		"\f\u0003\u009c\t\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0003\u0004\u00a4\b\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005\u00b2\b\u0005"+
		"\n\u0005\f\u0005\u00b5\t\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005"+
		"\u0005\u00c0\b\u0005\n\u0005\f\u0005\u00c3\t\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00e8\b\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0003\u0006\u0109\b\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0005\u0006\u0129\b\u0006\n\u0006\f\u0006\u012c"+
		"\t\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u0136\b\u0007\n\u0007\f\u0007"+
		"\u0139\t\u0007\u0003\u0007\u013b\b\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b"+
		"\u0147\b\b\n\b\f\b\u014a\t\b\u0001\b\u0003\b\u014d\b\b\u0001\b\u0000\u0002"+
		"\u0006\f\t\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0000\u0004\u0001"+
		"\u0000\u0016\u0018\u0001\u0000\u0019\u001a\u0001\u0000\u001b \u0001\u0000"+
		"!\"\u0172\u0000\u0017\u0001\u0000\u0000\u0000\u0002g\u0001\u0000\u0000"+
		"\u0000\u0004i\u0001\u0000\u0000\u0000\u0006\u0090\u0001\u0000\u0000\u0000"+
		"\b\u00a3\u0001\u0000\u0000\u0000\n\u00e7\u0001\u0000\u0000\u0000\f\u0108"+
		"\u0001\u0000\u0000\u0000\u000e\u012d\u0001\u0000\u0000\u0000\u0010\u014c"+
		"\u0001\u0000\u0000\u0000\u0012\u0013\u0003\u0002\u0001\u0000\u0013\u0014"+
		"\u0006\u0000\uffff\uffff\u0000\u0014\u0016\u0001\u0000\u0000\u0000\u0015"+
		"\u0012\u0001\u0000\u0000\u0000\u0016\u0019\u0001\u0000\u0000\u0000\u0017"+
		"\u0015\u0001\u0000\u0000\u0000\u0017\u0018\u0001\u0000\u0000\u0000\u0018"+
		"\u001a\u0001\u0000\u0000\u0000\u0019\u0017\u0001\u0000\u0000\u0000\u001a"+
		"\u001b\u0005\u0001\u0000\u0000\u001b\u001c\u0005$\u0000\u0000\u001c*\u0005"+
		"\u0002\u0000\u0000\u001d\u001e\u0003\b\u0004\u0000\u001e\u001f\u0005%"+
		"\u0000\u0000\u001f\'\u0006\u0000\uffff\uffff\u0000 !\u0005\u0003\u0000"+
		"\u0000!\"\u0003\b\u0004\u0000\"#\u0005%\u0000\u0000#$\u0006\u0000\uffff"+
		"\uffff\u0000$&\u0001\u0000\u0000\u0000% \u0001\u0000\u0000\u0000&)\u0001"+
		"\u0000\u0000\u0000\'%\u0001\u0000\u0000\u0000\'(\u0001\u0000\u0000\u0000"+
		"(+\u0001\u0000\u0000\u0000)\'\u0001\u0000\u0000\u0000*\u001d\u0001\u0000"+
		"\u0000\u0000*+\u0001\u0000\u0000\u0000+,\u0001\u0000\u0000\u0000,-\u0005"+
		"\u0004\u0000\u0000-6\u0005\u0005\u0000\u0000./\u0003\u0004\u0002\u0000"+
		"/0\u0006\u0000\uffff\uffff\u000005\u0001\u0000\u0000\u000012\u0003\n\u0005"+
		"\u000023\u0006\u0000\uffff\uffff\u000035\u0001\u0000\u0000\u00004.\u0001"+
		"\u0000\u0000\u000041\u0001\u0000\u0000\u000058\u0001\u0000\u0000\u0000"+
		"64\u0001\u0000\u0000\u000067\u0001\u0000\u0000\u000079\u0001\u0000\u0000"+
		"\u000086\u0001\u0000\u0000\u00009:\u0005\u0006\u0000\u0000:;\u0005\u0000"+
		"\u0000\u0001;<\u0006\u0000\uffff\uffff\u0000<\u0001\u0001\u0000\u0000"+
		"\u0000=>\u0003\u0006\u0003\u0000>?\u0006\u0001\uffff\uffff\u0000?C\u0001"+
		"\u0000\u0000\u0000@A\u0005\u0001\u0000\u0000AC\u0006\u0001\uffff\uffff"+
		"\u0000B=\u0001\u0000\u0000\u0000B@\u0001\u0000\u0000\u0000CD\u0001\u0000"+
		"\u0000\u0000DE\u0005%\u0000\u0000ES\u0005\u0002\u0000\u0000FG\u0003\b"+
		"\u0004\u0000GH\u0005%\u0000\u0000HP\u0006\u0001\uffff\uffff\u0000IJ\u0005"+
		"\u0003\u0000\u0000JK\u0003\b\u0004\u0000KL\u0005%\u0000\u0000LM\u0006"+
		"\u0001\uffff\uffff\u0000MO\u0001\u0000\u0000\u0000NI\u0001\u0000\u0000"+
		"\u0000OR\u0001\u0000\u0000\u0000PN\u0001\u0000\u0000\u0000PQ\u0001\u0000"+
		"\u0000\u0000QT\u0001\u0000\u0000\u0000RP\u0001\u0000\u0000\u0000SF\u0001"+
		"\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000TU\u0001\u0000\u0000\u0000"+
		"UV\u0005\u0004\u0000\u0000V_\u0005\u0005\u0000\u0000WX\u0003\u0004\u0002"+
		"\u0000XY\u0006\u0001\uffff\uffff\u0000Y^\u0001\u0000\u0000\u0000Z[\u0003"+
		"\n\u0005\u0000[\\\u0006\u0001\uffff\uffff\u0000\\^\u0001\u0000\u0000\u0000"+
		"]W\u0001\u0000\u0000\u0000]Z\u0001\u0000\u0000\u0000^a\u0001\u0000\u0000"+
		"\u0000_]\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000`b\u0001\u0000"+
		"\u0000\u0000a_\u0001\u0000\u0000\u0000bc\u0005\u0006\u0000\u0000ch\u0006"+
		"\u0001\uffff\uffff\u0000de\u0003\u0004\u0002\u0000ef\u0006\u0001\uffff"+
		"\uffff\u0000fh\u0001\u0000\u0000\u0000gB\u0001\u0000\u0000\u0000gd\u0001"+
		"\u0000\u0000\u0000h\u0003\u0001\u0000\u0000\u0000ij\u0003\u0006\u0003"+
		"\u0000jk\u0005%\u0000\u0000kq\u0006\u0002\uffff\uffff\u0000lm\u0005\u0003"+
		"\u0000\u0000mn\u0005%\u0000\u0000np\u0006\u0002\uffff\uffff\u0000ol\u0001"+
		"\u0000\u0000\u0000ps\u0001\u0000\u0000\u0000qo\u0001\u0000\u0000\u0000"+
		"qr\u0001\u0000\u0000\u0000rt\u0001\u0000\u0000\u0000sq\u0001\u0000\u0000"+
		"\u0000tu\u0005\u0007\u0000\u0000u\u0005\u0001\u0000\u0000\u0000vw\u0006"+
		"\u0003\uffff\uffff\u0000wx\u0005\b\u0000\u0000x\u0088\u0005\u0005\u0000"+
		"\u0000yz\u0003\u0006\u0003\u0000z{\u0005%\u0000\u0000{\u0081\u0006\u0003"+
		"\uffff\uffff\u0000|}\u0005\u0003\u0000\u0000}~\u0005%\u0000\u0000~\u0080"+
		"\u0006\u0003\uffff\uffff\u0000\u007f|\u0001\u0000\u0000\u0000\u0080\u0083"+
		"\u0001\u0000\u0000\u0000\u0081\u007f\u0001\u0000\u0000\u0000\u0081\u0082"+
		"\u0001\u0000\u0000\u0000\u0082\u0084\u0001\u0000\u0000\u0000\u0083\u0081"+
		"\u0001\u0000\u0000\u0000\u0084\u0085\u0005\u0007\u0000\u0000\u0085\u0087"+
		"\u0001\u0000\u0000\u0000\u0086y\u0001\u0000\u0000\u0000\u0087\u008a\u0001"+
		"\u0000\u0000\u0000\u0088\u0086\u0001\u0000\u0000\u0000\u0088\u0089\u0001"+
		"\u0000\u0000\u0000\u0089\u008b\u0001\u0000\u0000\u0000\u008a\u0088\u0001"+
		"\u0000\u0000\u0000\u008b\u008c\u0005\u0006\u0000\u0000\u008c\u0091\u0006"+
		"\u0003\uffff\uffff\u0000\u008d\u008e\u0003\b\u0004\u0000\u008e\u008f\u0006"+
		"\u0003\uffff\uffff\u0000\u008f\u0091\u0001\u0000\u0000\u0000\u0090v\u0001"+
		"\u0000\u0000\u0000\u0090\u008d\u0001\u0000\u0000\u0000\u0091\u009a\u0001"+
		"\u0000\u0000\u0000\u0092\u0093\n\u0002\u0000\u0000\u0093\u0094\u0005\t"+
		"\u0000\u0000\u0094\u0095\u0003\f\u0006\u0000\u0095\u0096\u0005\n\u0000"+
		"\u0000\u0096\u0097\u0006\u0003\uffff\uffff\u0000\u0097\u0099\u0001\u0000"+
		"\u0000\u0000\u0098\u0092\u0001\u0000\u0000\u0000\u0099\u009c\u0001\u0000"+
		"\u0000\u0000\u009a\u0098\u0001\u0000\u0000\u0000\u009a\u009b\u0001\u0000"+
		"\u0000\u0000\u009b\u0007\u0001\u0000\u0000\u0000\u009c\u009a\u0001\u0000"+
		"\u0000\u0000\u009d\u009e\u0005\u000b\u0000\u0000\u009e\u00a4\u0006\u0004"+
		"\uffff\uffff\u0000\u009f\u00a0\u0005\f\u0000\u0000\u00a0\u00a4\u0006\u0004"+
		"\uffff\uffff\u0000\u00a1\u00a2\u0005\r\u0000\u0000\u00a2\u00a4\u0006\u0004"+
		"\uffff\uffff\u0000\u00a3\u009d\u0001\u0000\u0000\u0000\u00a3\u009f\u0001"+
		"\u0000\u0000\u0000\u00a3\u00a1\u0001\u0000\u0000\u0000\u00a4\t\u0001\u0000"+
		"\u0000\u0000\u00a5\u00a6\u0005\u000e\u0000\u0000\u00a6\u00a7\u0003\f\u0006"+
		"\u0000\u00a7\u00a8\u0005\u0007\u0000\u0000\u00a8\u00a9\u0006\u0005\uffff"+
		"\uffff\u0000\u00a9\u00e8\u0001\u0000\u0000\u0000\u00aa\u00ab\u0005\u000f"+
		"\u0000\u0000\u00ab\u00ac\u0003\f\u0006\u0000\u00ac\u00b3\u0006\u0005\uffff"+
		"\uffff\u0000\u00ad\u00ae\u0005\u0003\u0000\u0000\u00ae\u00af\u0003\f\u0006"+
		"\u0000\u00af\u00b0\u0006\u0005\uffff\uffff\u0000\u00b0\u00b2\u0001\u0000"+
		"\u0000\u0000\u00b1\u00ad\u0001\u0000\u0000\u0000\u00b2\u00b5\u0001\u0000"+
		"\u0000\u0000\u00b3\u00b1\u0001\u0000\u0000\u0000\u00b3\u00b4\u0001\u0000"+
		"\u0000\u0000\u00b4\u00b6\u0001\u0000\u0000\u0000\u00b5\u00b3\u0001\u0000"+
		"\u0000\u0000\u00b6\u00b7\u0005\u0007\u0000\u0000\u00b7\u00e8\u0001\u0000"+
		"\u0000\u0000\u00b8\u00b9\u0005\u0010\u0000\u0000\u00b9\u00ba\u0003\f\u0006"+
		"\u0000\u00ba\u00c1\u0006\u0005\uffff\uffff\u0000\u00bb\u00bc\u0005\u0003"+
		"\u0000\u0000\u00bc\u00bd\u0003\f\u0006\u0000\u00bd\u00be\u0006\u0005\uffff"+
		"\uffff\u0000\u00be\u00c0\u0001\u0000\u0000\u0000\u00bf\u00bb\u0001\u0000"+
		"\u0000\u0000\u00c0\u00c3\u0001\u0000\u0000\u0000\u00c1\u00bf\u0001\u0000"+
		"\u0000\u0000\u00c1\u00c2\u0001\u0000\u0000\u0000\u00c2\u00c4\u0001\u0000"+
		"\u0000\u0000\u00c3\u00c1\u0001\u0000\u0000\u0000\u00c4\u00c5\u0005\u0007"+
		"\u0000\u0000\u00c5\u00e8\u0001\u0000\u0000\u0000\u00c6\u00c7\u0005\u0011"+
		"\u0000\u0000\u00c7\u00c8\u0005\u0002\u0000\u0000\u00c8\u00c9\u0003\f\u0006"+
		"\u0000\u00c9\u00ca\u0005\u0004\u0000\u0000\u00ca\u00cb\u0003\u0010\b\u0000"+
		"\u00cb\u00cc\u0006\u0005\uffff\uffff\u0000\u00cc\u00e8\u0001\u0000\u0000"+
		"\u0000\u00cd\u00ce\u0005\u0012\u0000\u0000\u00ce\u00cf\u0005\u0002\u0000"+
		"\u0000\u00cf\u00d0\u0003\f\u0006\u0000\u00d0\u00d1\u0005\u0004\u0000\u0000"+
		"\u00d1\u00d2\u0003\u0010\b\u0000\u00d2\u00d3\u0006\u0005\uffff\uffff\u0000"+
		"\u00d3\u00e8\u0001\u0000\u0000\u0000\u00d4\u00d5\u0005\u0012\u0000\u0000"+
		"\u00d5\u00d6\u0005\u0002\u0000\u0000\u00d6\u00d7\u0003\f\u0006\u0000\u00d7"+
		"\u00d8\u0005\u0004\u0000\u0000\u00d8\u00d9\u0003\u0010\b\u0000\u00d9\u00da"+
		"\u0005\u0013\u0000\u0000\u00da\u00db\u0003\u0010\b\u0000\u00db\u00dc\u0006"+
		"\u0005\uffff\uffff\u0000\u00dc\u00e8\u0001\u0000\u0000\u0000\u00dd\u00de"+
		"\u0003\f\u0006\u0000\u00de\u00df\u0005\u0014\u0000\u0000\u00df\u00e0\u0003"+
		"\f\u0006\u0000\u00e0\u00e1\u0005\u0007\u0000\u0000\u00e1\u00e2\u0006\u0005"+
		"\uffff\uffff\u0000\u00e2\u00e8\u0001\u0000\u0000\u0000\u00e3\u00e4\u0003"+
		"\u000e\u0007\u0000\u00e4\u00e5\u0005\u0007\u0000\u0000\u00e5\u00e6\u0006"+
		"\u0005\uffff\uffff\u0000\u00e6\u00e8\u0001\u0000\u0000\u0000\u00e7\u00a5"+
		"\u0001\u0000\u0000\u0000\u00e7\u00aa\u0001\u0000\u0000\u0000\u00e7\u00b8"+
		"\u0001\u0000\u0000\u0000\u00e7\u00c6\u0001\u0000\u0000\u0000\u00e7\u00cd"+
		"\u0001\u0000\u0000\u0000\u00e7\u00d4\u0001\u0000\u0000\u0000\u00e7\u00dd"+
		"\u0001\u0000\u0000\u0000\u00e7\u00e3\u0001\u0000\u0000\u0000\u00e8\u000b"+
		"\u0001\u0000\u0000\u0000\u00e9\u00ea\u0006\u0006\uffff\uffff\u0000\u00ea"+
		"\u00eb\u0005\u0002\u0000\u0000\u00eb\u00ec\u0003\f\u0006\u0000\u00ec\u00ed"+
		"\u0005\u0004\u0000\u0000\u00ed\u00ee\u0006\u0006\uffff\uffff\u0000\u00ee"+
		"\u0109\u0001\u0000\u0000\u0000\u00ef\u00f0\u0005\u0002\u0000\u0000\u00f0"+
		"\u00f1\u0003\b\u0004\u0000\u00f1\u00f2\u0005\u0004\u0000\u0000\u00f2\u00f3"+
		"\u0003\f\u0006\u000e\u00f3\u00f4\u0006\u0006\uffff\uffff\u0000\u00f4\u0109"+
		"\u0001\u0000\u0000\u0000\u00f5\u00f6\u0003\u000e\u0007\u0000\u00f6\u00f7"+
		"\u0006\u0006\uffff\uffff\u0000\u00f7\u0109\u0001\u0000\u0000\u0000\u00f8"+
		"\u00f9\u0005\u001a\u0000\u0000\u00f9\u00fa\u0003\f\u0006\u0006\u00fa\u00fb"+
		"\u0006\u0006\uffff\uffff\u0000\u00fb\u0109\u0001\u0000\u0000\u0000\u00fc"+
		"\u00fd\u0005#\u0000\u0000\u00fd\u00fe\u0003\f\u0006\u0005\u00fe\u00ff"+
		"\u0006\u0006\uffff\uffff\u0000\u00ff\u0109\u0001\u0000\u0000\u0000\u0100"+
		"\u0101\u0005%\u0000\u0000\u0101\u0109\u0006\u0006\uffff\uffff\u0000\u0102"+
		"\u0103\u0005&\u0000\u0000\u0103\u0109\u0006\u0006\uffff\uffff\u0000\u0104"+
		"\u0105\u0005(\u0000\u0000\u0105\u0109\u0006\u0006\uffff\uffff\u0000\u0106"+
		"\u0107\u0005\'\u0000\u0000\u0107\u0109\u0006\u0006\uffff\uffff\u0000\u0108"+
		"\u00e9\u0001\u0000\u0000\u0000\u0108\u00ef\u0001\u0000\u0000\u0000\u0108"+
		"\u00f5\u0001\u0000\u0000\u0000\u0108\u00f8\u0001\u0000\u0000\u0000\u0108"+
		"\u00fc\u0001\u0000\u0000\u0000\u0108\u0100\u0001\u0000\u0000\u0000\u0108"+
		"\u0102\u0001\u0000\u0000\u0000\u0108\u0104\u0001\u0000\u0000\u0000\u0108"+
		"\u0106\u0001\u0000\u0000\u0000\u0109\u012a\u0001\u0000\u0000\u0000\u010a"+
		"\u010b\n\n\u0000\u0000\u010b\u010c\u0007\u0000\u0000\u0000\u010c\u010d"+
		"\u0003\f\u0006\u000b\u010d\u010e\u0006\u0006\uffff\uffff\u0000\u010e\u0129"+
		"\u0001\u0000\u0000\u0000\u010f\u0110\n\t\u0000\u0000\u0110\u0111\u0007"+
		"\u0001\u0000\u0000\u0111\u0112\u0003\f\u0006\n\u0112\u0113\u0006\u0006"+
		"\uffff\uffff\u0000\u0113\u0129\u0001\u0000\u0000\u0000\u0114\u0115\n\b"+
		"\u0000\u0000\u0115\u0116\u0007\u0002\u0000\u0000\u0116\u0117\u0003\f\u0006"+
		"\t\u0117\u0118\u0006\u0006\uffff\uffff\u0000\u0118\u0129\u0001\u0000\u0000"+
		"\u0000\u0119\u011a\n\u0007\u0000\u0000\u011a\u011b\u0007\u0003\u0000\u0000"+
		"\u011b\u011c\u0003\f\u0006\b\u011c\u011d\u0006\u0006\uffff\uffff\u0000"+
		"\u011d\u0129\u0001\u0000\u0000\u0000\u011e\u011f\n\f\u0000\u0000\u011f"+
		"\u0120\u0005\t\u0000\u0000\u0120\u0121\u0003\f\u0006\u0000\u0121\u0122"+
		"\u0005\n\u0000\u0000\u0122\u0123\u0006\u0006\uffff\uffff\u0000\u0123\u0129"+
		"\u0001\u0000\u0000\u0000\u0124\u0125\n\u000b\u0000\u0000\u0125\u0126\u0005"+
		"\u0015\u0000\u0000\u0126\u0127\u0005%\u0000\u0000\u0127\u0129\u0006\u0006"+
		"\uffff\uffff\u0000\u0128\u010a\u0001\u0000\u0000\u0000\u0128\u010f\u0001"+
		"\u0000\u0000\u0000\u0128\u0114\u0001\u0000\u0000\u0000\u0128\u0119\u0001"+
		"\u0000\u0000\u0000\u0128\u011e\u0001\u0000\u0000\u0000\u0128\u0124\u0001"+
		"\u0000\u0000\u0000\u0129\u012c\u0001\u0000\u0000\u0000\u012a\u0128\u0001"+
		"\u0000\u0000\u0000\u012a\u012b\u0001\u0000\u0000\u0000\u012b\r\u0001\u0000"+
		"\u0000\u0000\u012c\u012a\u0001\u0000\u0000\u0000\u012d\u012e\u0005%\u0000"+
		"\u0000\u012e\u013a\u0005\u0002\u0000\u0000\u012f\u0130\u0003\f\u0006\u0000"+
		"\u0130\u0137\u0006\u0007\uffff\uffff\u0000\u0131\u0132\u0005\u0003\u0000"+
		"\u0000\u0132\u0133\u0003\f\u0006\u0000\u0133\u0134\u0006\u0007\uffff\uffff"+
		"\u0000\u0134\u0136\u0001\u0000\u0000\u0000\u0135\u0131\u0001\u0000\u0000"+
		"\u0000\u0136\u0139\u0001\u0000\u0000\u0000\u0137\u0135\u0001\u0000\u0000"+
		"\u0000\u0137\u0138\u0001\u0000\u0000\u0000\u0138\u013b\u0001\u0000\u0000"+
		"\u0000\u0139\u0137\u0001\u0000\u0000\u0000\u013a\u012f\u0001\u0000\u0000"+
		"\u0000\u013a\u013b\u0001\u0000\u0000\u0000\u013b\u013c\u0001\u0000\u0000"+
		"\u0000\u013c\u013d\u0005\u0004\u0000\u0000\u013d\u013e\u0006\u0007\uffff"+
		"\uffff\u0000\u013e\u000f\u0001\u0000\u0000\u0000\u013f\u0140\u0003\n\u0005"+
		"\u0000\u0140\u0141\u0006\b\uffff\uffff\u0000\u0141\u014d\u0001\u0000\u0000"+
		"\u0000\u0142\u0148\u0005\u0005\u0000\u0000\u0143\u0144\u0003\n\u0005\u0000"+
		"\u0144\u0145\u0006\b\uffff\uffff\u0000\u0145\u0147\u0001\u0000\u0000\u0000"+
		"\u0146\u0143\u0001\u0000\u0000\u0000\u0147\u014a\u0001\u0000\u0000\u0000"+
		"\u0148\u0146\u0001\u0000\u0000\u0000\u0148\u0149\u0001\u0000\u0000\u0000"+
		"\u0149\u014b\u0001\u0000\u0000\u0000\u014a\u0148\u0001\u0000\u0000\u0000"+
		"\u014b\u014d\u0005\u0006\u0000\u0000\u014c\u013f\u0001\u0000\u0000\u0000"+
		"\u014c\u0142\u0001\u0000\u0000\u0000\u014d\u0011\u0001\u0000\u0000\u0000"+
		"\u001b\u0017\'*46BPS]_gq\u0081\u0088\u0090\u009a\u00a3\u00b3\u00c1\u00e7"+
		"\u0108\u0128\u012a\u0137\u013a\u0148\u014c";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}