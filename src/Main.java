import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please provide a postfix expression.");
            System.out.println("Example: java Main \"1 2 + 3 *\"");
            return;
        }

        String expression = args[0];

        try {
            double result = evaluatePostfix(expression);
            System.out.println("Result: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static double evaluatePostfix(String expr) {

        Stack<Double> stack = new Stack<>();
        String[] tokens = expr.trim().split("\\s+");

        for (String token : tokens) {

            // If the token is a number, push it onto the stack
            try {
                double number = Double.parseDouble(token);
                stack.push(number);
                continue;
            } catch (NumberFormatException e) {
                // The token is not a number, so it should be an operator
            }

            // An operator requires two numbers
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
                        throw new IllegalArgumentException("Cannot divide by zero.");
                    }

                    result = leftOperand / rightOperand;
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Unknown operator: " + token
                    );
            }

            stack.push(result);
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression.");
        }

        return stack.pop();
    }
}