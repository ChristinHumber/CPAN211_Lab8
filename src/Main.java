import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        // Test with the lab requirement: "1 2 + 3 *" -> 9.0
        String expr = "1 2 + 3 *";
        
        // If an argument was passed via command line, use that instead
        if (args.length > 0) {
            expr = args[0];
        }

        double result = evaluatePostfix(expr);
        System.out.println("Expression: " + expr);
        System.out.println("Result: " + result);
    }

    public static double evaluatePostfix(String expr) {
        if (expr == null || expr.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be empty.");
        }

        Stack<Double> stack = new Stack<>();
        
        // Split expression into individual tokens separated by whitespace
        String[] tokens = expr.trim().split("\\s+");

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            // Check if the token is an operator
            if (isOperator(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression: not enough operands for " + token);
                }

                // First popped value is the right operand (op2)
                // Second popped value is the left operand (op1)
                double op2 = stack.pop();
                double op1 = stack.pop();

                double result = applyOperator(token.charAt(0), op1, op2);
                stack.push(result);
            } else {
                // If it's a number (operand), push it onto the stack
                try {
                    double operand = Double.parseDouble(token);
                    stack.push(operand);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid token in expression: " + token);
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression: too many operands left.");
        }

        return stack.pop();
    }

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    private static double applyOperator(char operator, double op1, double op2) {
        switch (operator) {
            case '+': return op1 + op2;
            case '-': return op1 - op2; // Order: left - right
            case '*': return op1 * op2;
            case '/': 
                if (op2 == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return op1 / op2; // Order: left / right
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }
}