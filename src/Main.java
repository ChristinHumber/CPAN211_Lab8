import java.util.Stack;

public class Main {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a postfix expression in quotation marks.");
            System.out.println("Example: java Main \"1 2 + 3 *\"");
            return;
        }

        try {
            double result = evaluatePostfix(args[0]);
            System.out.println("Result: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static double evaluatePostfix(String expr) {
        if (expr == null || expr.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be empty.");
        }

        Stack<Double> stack = new Stack<>();
        String[] tokens = expr.trim().split("\\s+");

        for (String token : tokens) {
            if (isOperator(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression.");
                }

                double rightOperand = stack.pop();
                double leftOperand = stack.pop();
                double result;

                switch (token) {
                    case "+":
                        result = leftOperand + rightOperand;
                        break;
                    case "-":
                        result = leftOperand - rightOperand;
                        break;
                    case "*":
                        result = leftOperand * rightOperand;
                        break;
                    case "/":
                        if (rightOperand == 0) {
                            throw new IllegalArgumentException("Division by zero is not allowed.");
                        }
                        result = leftOperand / rightOperand;
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported operator: " + token);
                }

                stack.push(result);
            } else {
                try {
                    stack.push(Double.parseDouble(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid token: " + token);
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression.");
        }

        return stack.pop();
    }

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-")
                || token.equals("*") || token.equals("/");
    }
}