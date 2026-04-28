import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Parser (Interpreter)
 * Parses and executes GravityLang code with arithmetic support.
 */
public class Parser {
    private final List<Token> tokens;
    private int index = 0;

    // Symbol Table to store variables (e.g., x -> 10)
    private final Map<String, Integer> symbolTable = new HashMap<>();

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public void parse() {
        while (index < tokens.size() && !tokens.get(index).type.equals("EOF")) {
            try {
                parseStatement();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                // Recover to next semicolon
                while (index < tokens.size()) {
                    Token t = tokens.get(index);
                    index++;
                    if (t.type.equals("SEPARATOR") && t.value.equals(";")) {
                        break;
                    }
                }
            }
        }
    }

    // Statement: int <id> = <expression> ;
    private void parseStatement() {
        // 1. match 'int'
        consume("KEYWORD", "int");

        // 2. match identifier
        Token idToken = consumeType("IDENTIFIER");
        String varName = idToken.value;

        // 3. match '='
        consume("OPERATOR", "=");

        // 4. parse expression
        int value = parseExpression();

        // 5. match ';'
        consume("SEPARATOR", ";");

        // Store result
        symbolTable.put(varName, value);
        System.out.println("DEBUG: Assigned " + varName + " = " + value);
        System.out.println("Syntax is valid");
    }

    // Expression: Term { ( + | - | * | / ) Term }
    private int parseExpression() {
        int left = parseTerm();

        while (index < tokens.size()) {
            Token t = tokens.get(index);
            if (t.type.equals("OPERATOR")
                    && (t.value.equals("+") || t.value.equals("-") || t.value.equals("*") || t.value.equals("/"))) {
                index++; // consume operator
                int right = parseTerm();

                switch (t.value) {
                    case "+":
                        left += right;
                        break;
                    case "-":
                        left -= right;
                        break;
                    case "*":
                        left *= right;
                        break;
                    case "/":
                        left /= right;
                        break;
                }
            } else {
                break;
            }
        }
        return left;
    }

    // Term: NUMBER | IDENTIFIER
    private int parseTerm() {
        Token t = tokens.get(index);
        index++;

        if (t.type.equals("NUMBER")) {
            return Integer.parseInt(t.value);
        } else if (t.type.equals("IDENTIFIER")) {
            if (!symbolTable.containsKey(t.value)) {
                throw new RuntimeException("Undefined variable: " + t.value);
            }
            return symbolTable.get(t.value);
        } else {
            throw new RuntimeException("Expected Number or Identifier but found " + t.value);
        }
    }

    private Token consume(String type, String value) {
        if (index >= tokens.size())
            throw new RuntimeException("Unexpected end of code");
        Token t = tokens.get(index);
        if (t.type.equals(type) && t.value.equals(value)) {
            index++;
            return t;
        }
        throw new RuntimeException("Expected " + value + " but found " + t.value);
    }

    private Token consumeType(String type) {
        if (index >= tokens.size())
            throw new RuntimeException("Unexpected end of code");
        Token t = tokens.get(index);
        if (t.type.equals(type)) {
            index++;
            return t;
        }
        throw new RuntimeException("Expected " + type + " but found " + t.type);
    }
}
