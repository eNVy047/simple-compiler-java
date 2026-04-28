package compiler;

import java.util.*;

class Parser {
    private List<Token> tokens;
    private int pos = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public ASTNode parseExpression() {
        return parseAddSub();
    }

    private ASTNode parseAddSub() {
        ASTNode node = parseMulDiv();

        while (pos < tokens.size() && 
              (tokens.get(pos).value.equals("+") || tokens.get(pos).value.equals("-"))) {

            String op = tokens.get(pos++).value;
            ASTNode right = parseMulDiv();
            node = new ASTNode(op, node, right);
        }
        return node;
    }

    private ASTNode parseMulDiv() {
        ASTNode node = parseFactor();

        while (pos < tokens.size() && 
              (tokens.get(pos).value.equals("*") || tokens.get(pos).value.equals("/"))) {

            String op = tokens.get(pos++).value;
            ASTNode right = parseFactor();
            node = new ASTNode(op, node, right);
        }
        return node;
    }

    private ASTNode parseFactor() {
        Token token = tokens.get(pos++);

        if (token.type.equals("NUMBER")) {
            return new ASTNode(token.value);
        }

        if (token.value.equals("(")) {
            ASTNode node = parseExpression();
            pos++; // skip ')'
            return node;
        }

        throw new RuntimeException("Invalid syntax");
    }
}
