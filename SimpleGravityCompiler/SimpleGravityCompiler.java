import java.util.List;
import java.util.Scanner;

/**
 * Main class for SimpleGravityCompiler.
 * Coordinates Lexer and the new Simple Syntax Checker (Parser).
 */
public class SimpleGravityCompiler {
    public static void main(String[] args) {
        System.out.println("--- SimpleGravityCompiler v2.0 (Step 3: Syntax Checker) ---");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nEnter code (e.g., 'int x = 10;') or type 'exit':");
            System.out.print("> ");

            if (!scanner.hasNextLine())
                break;
            String sourceCode = scanner.nextLine();

            if (sourceCode.equalsIgnoreCase("exit"))
                break;
            if (sourceCode.trim().isEmpty())
                continue;

            try {
                // 1. Lexical Analysis
                Lexer lexer = new Lexer(sourceCode);
                List<Token> tokens = lexer.tokenize();

                // 2. Syntax Checking
                Parser parser = new Parser(tokens);
                parser.parse();

            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
