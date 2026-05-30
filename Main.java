import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class Main {

    public static void main(String[] args) throws Exception {

        CharStream input = CharStreams.fromFileName("test.iot");

        IoTScriptLexer lexer = new IoTScriptLexer(input);

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        IoTScriptParser parser = new IoTScriptParser(tokens);

        ParseTree tree = parser.program();

        // ANÁLISIS SEMÁNTICO 
        SemanticAnalyzer analyzer = new SemanticAnalyzer(); 
        analyzer.visit(tree); 
        
        // GENERACIÓN DE CÓDIGO 
        CodeGenerator generator = new CodeGenerator(); 
        generator.visit(tree);
    }
}