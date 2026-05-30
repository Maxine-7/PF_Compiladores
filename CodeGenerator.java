public class CodeGenerator extends IoTScriptBaseVisitor<String> {

    // ==========================
    // DECLARACIÓN DE DISPOSITIVOS
    // ==========================
    @Override
    public String visitDev_decl(IoTScriptParser.Dev_declContext ctx) {

        String id = ctx.ID().getText();
        String type = ctx.type().getText();

        // Pseudocódigo
        System.out.println("PSEUDOCÓDIGO:");
        System.out.println("Declarar dispositivo " + id + " de tipo " + type);

        // Código intermedio
        System.out.println("CÓDIGO 3 DIRECCIONES:");
        System.out.println("DECLARE " + id + ", " + type);

        // JSON
        System.out.println("JSON:");
        System.out.println("{");
        System.out.println("  \"action\": \"declare\",");
        System.out.println("  \"device\": \"" + id + "\",");
        System.out.println("  \"type\": \"" + type + "\"");
        System.out.println("}");

        return null;
    }

    // ==========================
    // ASIGNACIONES
    // ==========================
    @Override
    public String visitAssignment(IoTScriptParser.AssignmentContext ctx) {

        String id = ctx.ID().getText();
        String value = ctx.value().getText();

        // Pseudocódigo
        System.out.println("PSEUDOCÓDIGO:");
        System.out.println("Asignar " + value + " al dispositivo " + id);

        // Código intermedio
        System.out.println("CÓDIGO 3 DIRECCIONES:");
        System.out.println(id + " = " + value);

        // JSON
        System.out.println("JSON:");
        System.out.println("{");
        System.out.println("  \"action\": \"set\",");
        System.out.println("  \"device\": \"" + id + "\",");
        System.out.println("  \"value\": \"" + value + "\"");
        System.out.println("}");

        return null;
    }
}
