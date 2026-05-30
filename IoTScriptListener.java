// Generated from IoTScript.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link IoTScriptParser}.
 */
public interface IoTScriptListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(IoTScriptParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(IoTScriptParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(IoTScriptParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(IoTScriptParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#definition}.
	 * @param ctx the parse tree
	 */
	void enterDefinition(IoTScriptParser.DefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#definition}.
	 * @param ctx the parse tree
	 */
	void exitDefinition(IoTScriptParser.DefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#connection}.
	 * @param ctx the parse tree
	 */
	void enterConnection(IoTScriptParser.ConnectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#connection}.
	 * @param ctx the parse tree
	 */
	void exitConnection(IoTScriptParser.ConnectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#dev_decl}.
	 * @param ctx the parse tree
	 */
	void enterDev_decl(IoTScriptParser.Dev_declContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#dev_decl}.
	 * @param ctx the parse tree
	 */
	void exitDev_decl(IoTScriptParser.Dev_declContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(IoTScriptParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(IoTScriptParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(IoTScriptParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(IoTScriptParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(IoTScriptParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(IoTScriptParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#read_op}.
	 * @param ctx the parse tree
	 */
	void enterRead_op(IoTScriptParser.Read_opContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#read_op}.
	 * @param ctx the parse tree
	 */
	void exitRead_op(IoTScriptParser.Read_opContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#event_loop}.
	 * @param ctx the parse tree
	 */
	void enterEvent_loop(IoTScriptParser.Event_loopContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#event_loop}.
	 * @param ctx the parse tree
	 */
	void exitEvent_loop(IoTScriptParser.Event_loopContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#if_stmt}.
	 * @param ctx the parse tree
	 */
	void enterIf_stmt(IoTScriptParser.If_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#if_stmt}.
	 * @param ctx the parse tree
	 */
	void exitIf_stmt(IoTScriptParser.If_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(IoTScriptParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(IoTScriptParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTScriptParser#system_call}.
	 * @param ctx the parse tree
	 */
	void enterSystem_call(IoTScriptParser.System_callContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTScriptParser#system_call}.
	 * @param ctx the parse tree
	 */
	void exitSystem_call(IoTScriptParser.System_callContext ctx);
}