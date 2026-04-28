package compiler;

import java.util.*;

public class MainCompiler {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== 🚀 Interactive Compiler Test ===");
        System.out.println("Enter an expression (e.g., 2*3+4) or 'exit' to quit:");

        while (true) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) break;
            if (input.isEmpty()) continue;

            try {
                // 1. Lexer
                Lexer lexer = new Lexer(input);
                List<Token> tokens = lexer.tokenize();

                // 2. Parser
                Parser parser = new Parser(tokens);
                ASTNode ast = parser.parseExpression();

                // 3. TAC Generation
                TACGenerator tacGen = new TACGenerator();
                List<String> tac = tacGen.generate(ast);

                System.out.println("--- TAC ---");
                for (String line : tac) System.out.println(line);

                // 4. DAG Optimization
                DAGOptimizer optimizer = new DAGOptimizer();
                List<String> optimized = optimizer.optimize(tac);

                System.out.println("\n--- Optimized TAC ---");
                for (String line : optimized) System.out.println(line);

                // 5. Assembly
                System.out.println("\n--- Assembly ---");
                for (String line : optimized) {
                    System.out.println("MOV " + line.replace(" = ", ", "));
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
        System.out.println("Exiting compiler test...");
    }
}
