package compiler;

import java.util.*;

class TACGenerator {
    private int tempCount = 1;
    private List<String> code = new ArrayList<>();

    public List<String> generate(ASTNode node) {
        generateTAC(node);
        return code;
    }

    private String generateTAC(ASTNode node) {
        if (node.left == null && node.right == null) {
            return node.value;
        }

        String left = generateTAC(node.left);
        String right = generateTAC(node.right);

        String temp = "t" + tempCount++;
        code.add(temp + " = " + left + " " + node.value + " " + right);

        return temp;
    }
}
