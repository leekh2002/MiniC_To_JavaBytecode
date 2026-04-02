package generated;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class IRParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, BINARY_OP=11, UNARY_OP=12, BRANCH_OP=13, CBRANCH_OP=14, CALL_OP=15, 
		RETURN_OP=16, VOID=17, INT=18, FUNCTION_START=19, FUNCTION_END=20, IDENT=21, 
		LITERAL=22, DecimalConstant=23, OctalConstant=24, HexadecimalConstant=25, 
		WS=26, NEWLINE=27;
	public static final int
		RULE_program = 0, RULE_function = 1, RULE_instructions = 2, RULE_instruction = 3, 
		RULE_label = 4, RULE_assign_instruction = 5, RULE_branch_instruction = 6, 
		RULE_call_instruction = 7, RULE_return_instruction = 8, RULE_array_decl = 9, 
		RULE_type_spec = 10, RULE_operand = 11;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "function", "instructions", "instruction", "label", "assign_instruction", 
			"branch_instruction", "call_instruction", "return_instruction", "array_decl", 
			"type_spec", "operand"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'('", "')'", "':'", "'='", "'['", "']'", "'addr'", "','", "'new'", 
			"'[]'", null, null, "'jump'", "'cjump'", "'call'", "'return'", "'V'", 
			"'I'", "'function'", "'end function'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, "BINARY_OP", 
			"UNARY_OP", "BRANCH_OP", "CBRANCH_OP", "CALL_OP", "RETURN_OP", "VOID", 
			"INT", "FUNCTION_START", "FUNCTION_END", "IDENT", "LITERAL", "DecimalConstant", 
			"OctalConstant", "HexadecimalConstant", "WS", "NEWLINE"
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
	public String getGrammarFileName() { return "IR.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public IRParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public List<FunctionContext> function() {
			return getRuleContexts(FunctionContext.class);
		}
		public FunctionContext function(int i) {
			return getRuleContext(FunctionContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitProgram(this);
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
			setState(25); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(24);
				function();
				}
				}
				setState(27); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==FUNCTION_START );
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
	public static class FunctionContext extends ParserRuleContext {
		public TerminalNode FUNCTION_START() { return getToken(IRParser.FUNCTION_START, 0); }
		public List<TerminalNode> IDENT() { return getTokens(IRParser.IDENT); }
		public TerminalNode IDENT(int i) {
			return getToken(IRParser.IDENT, i);
		}
		public List<Type_specContext> type_spec() {
			return getRuleContexts(Type_specContext.class);
		}
		public Type_specContext type_spec(int i) {
			return getRuleContext(Type_specContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(IRParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(IRParser.NEWLINE, i);
		}
		public InstructionsContext instructions() {
			return getRuleContext(InstructionsContext.class,0);
		}
		public TerminalNode FUNCTION_END() { return getToken(IRParser.FUNCTION_END, 0); }
		public FunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_function; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitFunction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionContext function() throws RecognitionException {
		FunctionContext _localctx = new FunctionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_function);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(29);
			match(FUNCTION_START);
			setState(30);
			match(IDENT);
			setState(31);
			match(T__0);
			setState(37);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==VOID || _la==INT) {
				{
				{
				setState(32);
				type_spec();
				setState(33);
				match(IDENT);
				}
				}
				setState(39);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(40);
			match(T__1);
			setState(41);
			type_spec();
			setState(42);
			match(NEWLINE);
			setState(43);
			instructions();
			setState(44);
			match(FUNCTION_END);
			setState(45);
			match(NEWLINE);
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
	public static class InstructionsContext extends ParserRuleContext {
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(IRParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(IRParser.NEWLINE, i);
		}
		public InstructionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instructions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterInstructions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitInstructions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitInstructions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionsContext instructions() throws RecognitionException {
		InstructionsContext _localctx = new InstructionsContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_instructions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(52);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2187296L) != 0)) {
				{
				{
				setState(47);
				instruction();
				setState(48);
				match(NEWLINE);
				}
				}
				setState(54);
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
	public static class InstructionContext extends ParserRuleContext {
		public Assign_instructionContext assign_instruction() {
			return getRuleContext(Assign_instructionContext.class,0);
		}
		public Branch_instructionContext branch_instruction() {
			return getRuleContext(Branch_instructionContext.class,0);
		}
		public Call_instructionContext call_instruction() {
			return getRuleContext(Call_instructionContext.class,0);
		}
		public Return_instructionContext return_instruction() {
			return getRuleContext(Return_instructionContext.class,0);
		}
		public Array_declContext array_decl() {
			return getRuleContext(Array_declContext.class,0);
		}
		public LabelContext label() {
			return getRuleContext(LabelContext.class,0);
		}
		public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitInstruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitInstruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_instruction);
		try {
			setState(61);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(55);
				assign_instruction();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(56);
				branch_instruction();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(57);
				call_instruction();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(58);
				return_instruction();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(59);
				array_decl();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(60);
				label();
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
	public static class LabelContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(IRParser.IDENT, 0); }
		public LabelContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_label; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterLabel(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitLabel(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitLabel(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LabelContext label() throws RecognitionException {
		LabelContext _localctx = new LabelContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_label);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(63);
			match(IDENT);
			setState(64);
			match(T__2);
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
	public static class Assign_instructionContext extends ParserRuleContext {
		public List<TerminalNode> IDENT() { return getTokens(IRParser.IDENT); }
		public TerminalNode IDENT(int i) {
			return getToken(IRParser.IDENT, i);
		}
		public List<OperandContext> operand() {
			return getRuleContexts(OperandContext.class);
		}
		public OperandContext operand(int i) {
			return getRuleContext(OperandContext.class,i);
		}
		public TerminalNode BINARY_OP() { return getToken(IRParser.BINARY_OP, 0); }
		public TerminalNode UNARY_OP() { return getToken(IRParser.UNARY_OP, 0); }
		public Assign_instructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assign_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterAssign_instruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitAssign_instruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitAssign_instruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Assign_instructionContext assign_instruction() throws RecognitionException {
		Assign_instructionContext _localctx = new Assign_instructionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_assign_instruction);
		try {
			setState(93);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(66);
				match(IDENT);
				setState(67);
				match(T__3);
				setState(68);
				operand();
				setState(69);
				match(BINARY_OP);
				setState(70);
				operand();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(72);
				match(IDENT);
				setState(73);
				match(T__3);
				setState(74);
				match(UNARY_OP);
				setState(75);
				operand();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(76);
				match(IDENT);
				setState(77);
				match(T__3);
				setState(78);
				operand();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(79);
				match(T__4);
				setState(80);
				match(IDENT);
				setState(81);
				match(T__5);
				setState(82);
				match(T__3);
				setState(83);
				operand();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(84);
				match(IDENT);
				setState(85);
				match(T__3);
				setState(86);
				match(T__4);
				setState(87);
				match(IDENT);
				setState(88);
				match(T__5);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(89);
				match(IDENT);
				setState(90);
				match(T__3);
				setState(91);
				match(T__6);
				setState(92);
				match(IDENT);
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
	public static class Branch_instructionContext extends ParserRuleContext {
		public TerminalNode BRANCH_OP() { return getToken(IRParser.BRANCH_OP, 0); }
		public TerminalNode IDENT() { return getToken(IRParser.IDENT, 0); }
		public TerminalNode CBRANCH_OP() { return getToken(IRParser.CBRANCH_OP, 0); }
		public OperandContext operand() {
			return getRuleContext(OperandContext.class,0);
		}
		public Branch_instructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_branch_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterBranch_instruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitBranch_instruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitBranch_instruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Branch_instructionContext branch_instruction() throws RecognitionException {
		Branch_instructionContext _localctx = new Branch_instructionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_branch_instruction);
		try {
			setState(101);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BRANCH_OP:
				enterOuterAlt(_localctx, 1);
				{
				setState(95);
				match(BRANCH_OP);
				setState(96);
				match(IDENT);
				}
				break;
			case CBRANCH_OP:
				enterOuterAlt(_localctx, 2);
				{
				setState(97);
				match(CBRANCH_OP);
				setState(98);
				operand();
				setState(99);
				match(IDENT);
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
	public static class Call_instructionContext extends ParserRuleContext {
		public List<TerminalNode> IDENT() { return getTokens(IRParser.IDENT); }
		public TerminalNode IDENT(int i) {
			return getToken(IRParser.IDENT, i);
		}
		public TerminalNode CALL_OP() { return getToken(IRParser.CALL_OP, 0); }
		public List<OperandContext> operand() {
			return getRuleContexts(OperandContext.class);
		}
		public OperandContext operand(int i) {
			return getRuleContext(OperandContext.class,i);
		}
		public Call_instructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_call_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterCall_instruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitCall_instruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitCall_instruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Call_instructionContext call_instruction() throws RecognitionException {
		Call_instructionContext _localctx = new Call_instructionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_call_instruction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(103);
			match(IDENT);
			setState(104);
			match(T__3);
			setState(105);
			match(CALL_OP);
			setState(106);
			match(IDENT);
			setState(107);
			match(T__0);
			setState(116);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENT || _la==LITERAL) {
				{
				setState(108);
				operand();
				setState(113);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__7) {
					{
					{
					setState(109);
					match(T__7);
					setState(110);
					operand();
					}
					}
					setState(115);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(118);
			match(T__1);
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
	public static class Return_instructionContext extends ParserRuleContext {
		public TerminalNode RETURN_OP() { return getToken(IRParser.RETURN_OP, 0); }
		public OperandContext operand() {
			return getRuleContext(OperandContext.class,0);
		}
		public Return_instructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_return_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterReturn_instruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitReturn_instruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitReturn_instruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Return_instructionContext return_instruction() throws RecognitionException {
		Return_instructionContext _localctx = new Return_instructionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_return_instruction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(120);
			match(RETURN_OP);
			setState(122);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENT || _la==LITERAL) {
				{
				setState(121);
				operand();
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
	public static class Array_declContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(IRParser.IDENT, 0); }
		public Type_specContext type_spec() {
			return getRuleContext(Type_specContext.class,0);
		}
		public OperandContext operand() {
			return getRuleContext(OperandContext.class,0);
		}
		public Array_declContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_array_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterArray_decl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitArray_decl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitArray_decl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Array_declContext array_decl() throws RecognitionException {
		Array_declContext _localctx = new Array_declContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_array_decl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			match(IDENT);
			setState(125);
			match(T__3);
			setState(126);
			match(T__8);
			setState(127);
			type_spec();
			setState(128);
			match(T__4);
			setState(129);
			operand();
			setState(130);
			match(T__5);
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
	public static class Type_specContext extends ParserRuleContext {
		public TerminalNode VOID() { return getToken(IRParser.VOID, 0); }
		public TerminalNode INT() { return getToken(IRParser.INT, 0); }
		public Type_specContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_spec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterType_spec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitType_spec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitType_spec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_specContext type_spec() throws RecognitionException {
		Type_specContext _localctx = new Type_specContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_type_spec);
		try {
			setState(138);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(132);
				match(VOID);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(133);
				match(INT);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(134);
				match(VOID);
				setState(135);
				match(T__9);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(136);
				match(INT);
				setState(137);
				match(T__9);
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
	public static class OperandContext extends ParserRuleContext {
		public TerminalNode IDENT() { return getToken(IRParser.IDENT, 0); }
		public TerminalNode LITERAL() { return getToken(IRParser.LITERAL, 0); }
		public OperandContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operand; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).enterOperand(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IRListener ) ((IRListener)listener).exitOperand(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof IRVisitor ) return ((IRVisitor<? extends T>)visitor).visitOperand(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OperandContext operand() throws RecognitionException {
		OperandContext _localctx = new OperandContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_operand);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			_la = _input.LA(1);
			if ( !(_la==IDENT || _la==LITERAL) ) {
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

	public static final String _serializedATN =
		"\u0004\u0001\u001b\u008f\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0001\u0000\u0004\u0000\u001a\b\u0000\u000b\u0000\f\u0000\u001b\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005"+
		"\u0001$\b\u0001\n\u0001\f\u0001\'\t\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0005\u00023\b\u0002\n\u0002\f\u00026\t\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003"+
		"\u0003>\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0003\u0005^\b\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006f\b\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0005\u0007p\b\u0007\n\u0007\f\u0007s\t\u0007\u0003"+
		"\u0007u\b\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0003\b{\b\b\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u008b\b\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0000\u0000\f\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010"+
		"\u0012\u0014\u0016\u0000\u0001\u0001\u0000\u0015\u0016\u0096\u0000\u0019"+
		"\u0001\u0000\u0000\u0000\u0002\u001d\u0001\u0000\u0000\u0000\u00044\u0001"+
		"\u0000\u0000\u0000\u0006=\u0001\u0000\u0000\u0000\b?\u0001\u0000\u0000"+
		"\u0000\n]\u0001\u0000\u0000\u0000\fe\u0001\u0000\u0000\u0000\u000eg\u0001"+
		"\u0000\u0000\u0000\u0010x\u0001\u0000\u0000\u0000\u0012|\u0001\u0000\u0000"+
		"\u0000\u0014\u008a\u0001\u0000\u0000\u0000\u0016\u008c\u0001\u0000\u0000"+
		"\u0000\u0018\u001a\u0003\u0002\u0001\u0000\u0019\u0018\u0001\u0000\u0000"+
		"\u0000\u001a\u001b\u0001\u0000\u0000\u0000\u001b\u0019\u0001\u0000\u0000"+
		"\u0000\u001b\u001c\u0001\u0000\u0000\u0000\u001c\u0001\u0001\u0000\u0000"+
		"\u0000\u001d\u001e\u0005\u0013\u0000\u0000\u001e\u001f\u0005\u0015\u0000"+
		"\u0000\u001f%\u0005\u0001\u0000\u0000 !\u0003\u0014\n\u0000!\"\u0005\u0015"+
		"\u0000\u0000\"$\u0001\u0000\u0000\u0000# \u0001\u0000\u0000\u0000$\'\u0001"+
		"\u0000\u0000\u0000%#\u0001\u0000\u0000\u0000%&\u0001\u0000\u0000\u0000"+
		"&(\u0001\u0000\u0000\u0000\'%\u0001\u0000\u0000\u0000()\u0005\u0002\u0000"+
		"\u0000)*\u0003\u0014\n\u0000*+\u0005\u001b\u0000\u0000+,\u0003\u0004\u0002"+
		"\u0000,-\u0005\u0014\u0000\u0000-.\u0005\u001b\u0000\u0000.\u0003\u0001"+
		"\u0000\u0000\u0000/0\u0003\u0006\u0003\u000001\u0005\u001b\u0000\u0000"+
		"13\u0001\u0000\u0000\u00002/\u0001\u0000\u0000\u000036\u0001\u0000\u0000"+
		"\u000042\u0001\u0000\u0000\u000045\u0001\u0000\u0000\u00005\u0005\u0001"+
		"\u0000\u0000\u000064\u0001\u0000\u0000\u00007>\u0003\n\u0005\u00008>\u0003"+
		"\f\u0006\u00009>\u0003\u000e\u0007\u0000:>\u0003\u0010\b\u0000;>\u0003"+
		"\u0012\t\u0000<>\u0003\b\u0004\u0000=7\u0001\u0000\u0000\u0000=8\u0001"+
		"\u0000\u0000\u0000=9\u0001\u0000\u0000\u0000=:\u0001\u0000\u0000\u0000"+
		"=;\u0001\u0000\u0000\u0000=<\u0001\u0000\u0000\u0000>\u0007\u0001\u0000"+
		"\u0000\u0000?@\u0005\u0015\u0000\u0000@A\u0005\u0003\u0000\u0000A\t\u0001"+
		"\u0000\u0000\u0000BC\u0005\u0015\u0000\u0000CD\u0005\u0004\u0000\u0000"+
		"DE\u0003\u0016\u000b\u0000EF\u0005\u000b\u0000\u0000FG\u0003\u0016\u000b"+
		"\u0000G^\u0001\u0000\u0000\u0000HI\u0005\u0015\u0000\u0000IJ\u0005\u0004"+
		"\u0000\u0000JK\u0005\f\u0000\u0000K^\u0003\u0016\u000b\u0000LM\u0005\u0015"+
		"\u0000\u0000MN\u0005\u0004\u0000\u0000N^\u0003\u0016\u000b\u0000OP\u0005"+
		"\u0005\u0000\u0000PQ\u0005\u0015\u0000\u0000QR\u0005\u0006\u0000\u0000"+
		"RS\u0005\u0004\u0000\u0000S^\u0003\u0016\u000b\u0000TU\u0005\u0015\u0000"+
		"\u0000UV\u0005\u0004\u0000\u0000VW\u0005\u0005\u0000\u0000WX\u0005\u0015"+
		"\u0000\u0000X^\u0005\u0006\u0000\u0000YZ\u0005\u0015\u0000\u0000Z[\u0005"+
		"\u0004\u0000\u0000[\\\u0005\u0007\u0000\u0000\\^\u0005\u0015\u0000\u0000"+
		"]B\u0001\u0000\u0000\u0000]H\u0001\u0000\u0000\u0000]L\u0001\u0000\u0000"+
		"\u0000]O\u0001\u0000\u0000\u0000]T\u0001\u0000\u0000\u0000]Y\u0001\u0000"+
		"\u0000\u0000^\u000b\u0001\u0000\u0000\u0000_`\u0005\r\u0000\u0000`f\u0005"+
		"\u0015\u0000\u0000ab\u0005\u000e\u0000\u0000bc\u0003\u0016\u000b\u0000"+
		"cd\u0005\u0015\u0000\u0000df\u0001\u0000\u0000\u0000e_\u0001\u0000\u0000"+
		"\u0000ea\u0001\u0000\u0000\u0000f\r\u0001\u0000\u0000\u0000gh\u0005\u0015"+
		"\u0000\u0000hi\u0005\u0004\u0000\u0000ij\u0005\u000f\u0000\u0000jk\u0005"+
		"\u0015\u0000\u0000kt\u0005\u0001\u0000\u0000lq\u0003\u0016\u000b\u0000"+
		"mn\u0005\b\u0000\u0000np\u0003\u0016\u000b\u0000om\u0001\u0000\u0000\u0000"+
		"ps\u0001\u0000\u0000\u0000qo\u0001\u0000\u0000\u0000qr\u0001\u0000\u0000"+
		"\u0000ru\u0001\u0000\u0000\u0000sq\u0001\u0000\u0000\u0000tl\u0001\u0000"+
		"\u0000\u0000tu\u0001\u0000\u0000\u0000uv\u0001\u0000\u0000\u0000vw\u0005"+
		"\u0002\u0000\u0000w\u000f\u0001\u0000\u0000\u0000xz\u0005\u0010\u0000"+
		"\u0000y{\u0003\u0016\u000b\u0000zy\u0001\u0000\u0000\u0000z{\u0001\u0000"+
		"\u0000\u0000{\u0011\u0001\u0000\u0000\u0000|}\u0005\u0015\u0000\u0000"+
		"}~\u0005\u0004\u0000\u0000~\u007f\u0005\t\u0000\u0000\u007f\u0080\u0003"+
		"\u0014\n\u0000\u0080\u0081\u0005\u0005\u0000\u0000\u0081\u0082\u0003\u0016"+
		"\u000b\u0000\u0082\u0083\u0005\u0006\u0000\u0000\u0083\u0013\u0001\u0000"+
		"\u0000\u0000\u0084\u008b\u0005\u0011\u0000\u0000\u0085\u008b\u0005\u0012"+
		"\u0000\u0000\u0086\u0087\u0005\u0011\u0000\u0000\u0087\u008b\u0005\n\u0000"+
		"\u0000\u0088\u0089\u0005\u0012\u0000\u0000\u0089\u008b\u0005\n\u0000\u0000"+
		"\u008a\u0084\u0001\u0000\u0000\u0000\u008a\u0085\u0001\u0000\u0000\u0000"+
		"\u008a\u0086\u0001\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000"+
		"\u008b\u0015\u0001\u0000\u0000\u0000\u008c\u008d\u0007\u0000\u0000\u0000"+
		"\u008d\u0017\u0001\u0000\u0000\u0000\n\u001b%4=]eqtz\u008a";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}