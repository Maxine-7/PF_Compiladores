import java.util.HashMap;

public class SemanticAnalyzer extends IoTScriptBaseVisitor<Void> {

    HashMap<String, Symbol> symbolTable = new HashMap<>();

    @Override
    public Void visitDev_decl(IoTScriptParser.Dev_declContext ctx) {

        String name = ctx.ID().getText();
        String type = ctx.type().getText();

        if (symbolTable.containsKey(name)) {
            System.out.println("Error semántico: variable ya declarada -> " + name);
        } else {
            symbolTable.put(name, new Symbol(name, type, null));
            System.out.println("Variable declarada: " + name + " tipo " + type);
        }

        return null;
    }

    @Override
    public Void visitAssignment(IoTScriptParser.AssignmentContext ctx) {

        String varName = ctx.ID().getText();

        if (!symbolTable.containsKey(varName)) {
            System.out.println("Error semántico: variable no declarada -> " + varName);
        }

        return null;
    }
}