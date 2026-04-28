package compiler;

import java.util.*;

class DAGOptimizer {

    public List<String> optimize(List<String> tac) {
        Map<String, String> exprMap = new HashMap<>();
        List<String> optimized = new ArrayList<>();

        for (String line : tac) {
            String[] parts = line.split(" = ");
            String lhs = parts[0];
            String rhs = parts[1];

            if (exprMap.containsKey(rhs)) {
                optimized.add(lhs + " = " + exprMap.get(rhs));
            } else {
                exprMap.put(rhs, lhs);
                optimized.add(line);
            }
        }
        return optimized;
    }
}
