import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        // Example from the lab description: (1 + 2) * 3 -> 1 2 + 3 *
        String[] testExpressions = {
                "1 2 + 3 *",
                "4 2 /",
                "5 1 2 + 4 * + 3 -",
                "10 2 8 * + 3 -"
        };

        for (String expr : testExpressions) {
            double result = evaluatePostfix(expr);
            System.out.println("Postfix: \"" + expr + "\" = " + result);
        }
    }

    public static double evaluatePostfix(String expr) {
        Stack<Double> stack = new Stack<>();

        // Split on whitespace to get each token (operand or operator)
        String[] tokens = expr.trim().split("\\s+");

        for (String token : tokens) {
            if (isOperator(token)) {
                // Need at least two operands on the stack to apply an operator
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression: " + expr);
                }

                // Pop the two most recently pushed operands.
                // The second one popped was pushed first, so it is the left-hand operand.
                double rightOperand = stack.pop();
                double leftOperand = stack.pop();

                double result = applyOperator(token, leftOperand, rightOperand);
                stack.push(result);
            } else {
                // Token is an operand (constant) -> push onto the stack
                try {
                    double value = Double.parseDouble(token);
                    stack.push(value);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid token in expression: " + token);
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression: " + expr);
        }

        return stack.pop();
    }

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-")
                || token.equals("*") || token.equals("/");
    }

    private static double applyOperator(String operator, double left, double right) {
        switch (operator) {
            case "+":
                return left + right;
            case "-":
                return left - right;
            case "*":
                return left * right;
            case "/":
                if (right == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return left / right;
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }
}