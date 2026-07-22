import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        String expression = "1 2 + 3 *";

        double result = evaluatePostfix(expression);

        System.out.println("Expression: " + expression);
        System.out.println("Result: " + result);
    }

    public static double evaluatePostfix(String expr) {

        Stack<Double> stack = new Stack<>();

        String[] tokens = expr.split("\\s+");

        for (String token : tokens) {

            // If token is a number
            if (token.matches("-?\\d+(\\.\\d+)?")) {
                stack.push(Double.parseDouble(token));
            }
            // Otherwise it's an operator
            else {

                double operand2 = stack.pop();
                double operand1 = stack.pop();

                switch (token) {

                    case "+":
                        stack.push(operand1 + operand2);
                        break;

                    case "-":
                        stack.push(operand1 - operand2);
                        break;

                    case "*":
                        stack.push(operand1 * operand2);
                        break;

                    case "/":
                        stack.push(operand1 / operand2);
                        break;

                    default:
                        throw new IllegalArgumentException(
                                "Invalid operator: " + token);
                }
            }
        }

        return stack.pop();
    }
}
