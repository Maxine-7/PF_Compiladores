// Generated from IoTScript.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link IoTScriptParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface IoTScriptVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(IoTScriptParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(IoTScriptParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinition(IoTScriptParser.DefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#connection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConnection(IoTScriptParser.ConnectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#dev_decl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDev_decl(IoTScriptParser.Dev_declContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(IoTScriptParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(IoTScriptParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(IoTScriptParser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#read_op}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRead_op(IoTScriptParser.Read_opContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#event_loop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEvent_loop(IoTScriptParser.Event_loopContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#if_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf_stmt(IoTScriptParser.If_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition(IoTScriptParser.ConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IoTScriptParser#system_call}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSystem_call(IoTScriptParser.System_callContext ctx);
}