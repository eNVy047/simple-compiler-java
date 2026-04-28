import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Lexer (Lexical Analyzer) converts raw source code into a list of Tokens.
 * This version uses String types for Tokens, as requested in Step 2.
 */
public class Lexer {
    private final String source;
    private int position = 0;

    public Lexer(String source) {
        this.source = source;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (position < source.length()) {
            char current = source.charAt(position);

            // Skip whitespace
            if (Character.isWhitespace(current)) {
                position++;
                continue;
            }

            // Handle Identifiers and Keywords
            if (Character.isLetter(current)) {
                StringBuilder builder = new StringBuilder();
                while (position < source.length() && Character.isLetterOrDigit(source.charAt(position))) {
                    builder.append(source.charAt(position));
                    position++;
                }
                String text = builder.toString();
                if (text.equals("int") || text.equals("if") || text.equals("else") ||
                        text.equals("while") || text.equals("return")) {
                    tokens.add(new Token("KEYWORD", text));
                } else {
                    tokens.add(new Token("IDENTIFIER", text));
                }
                continue;
            }

            // Handle Numbers
            if (Character.isDigit(current)) {
                StringBuilder builder = new StringBuilder();
                while (position < source.length() && Character.isDigit(source.charAt(position))) {
                    builder.append(source.charAt(position));
                    position++;
                }
                tokens.add(new Token("NUMBER", builder.toString()));
                continue;
            }

            // Handle Operators and Separators
            switch (current) {
                case '=':
                case '+':
                case '-':
                case '*':
                case '/':
                    tokens.add(new Token("OPERATOR", String.valueOf(current)));
                    break;
                case ';':
                case '(':
                case ')':
                case '{':
                case '}':
                    tokens.add(new Token("SEPARATOR", String.valueOf(current)));
                    break;
                default:
                    throw new RuntimeException("Unexpected character: " + current);
            }
            position++;
        }

        tokens.add(new Token("EOF", ""));
        return tokens;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Interactive Lexer (String-based Token Update) ---");
        System.out.println("Enter code to tokenize (type 'exit' to quit):");

        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine())
                break;
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit"))
                break;
            if (input.trim().isEmpty())
                continue;

            try {
                Lexer lexer = new Lexer(input);
                List<Token> tokens = lexer.tokenize();
                for (Token token : tokens) {
                    if (!token.type.equals("EOF")) {
                        token.print();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
