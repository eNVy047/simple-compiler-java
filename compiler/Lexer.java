package compiler;

import java.util.*;

class Lexer {
    private String input;
    private int pos = 0;

    public Lexer(String input) {
        this.input = input;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isDigit(c)) {
                String num = "";
                while (pos < input.length() && Character.isDigit(input.charAt(pos))) {
                    num += input.charAt(pos++);
                }
                tokens.add(new Token("NUMBER", num));
                continue;
            }

            if ("+-*/()=".indexOf(c) != -1) {
                tokens.add(new Token("OP", String.valueOf(c)));
            }

            pos++;
        }
        return tokens;
    }
}
