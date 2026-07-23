import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        System.out.println(evaluatePostfix("2 3 +")); // 5.0
        System.out.println(evaluatePostfix("5 1 2 + 4 * + 3 -")); // 14.0
        System.out.println(evaluatePostfix("10 2 /")); // 5.0
        System.out.println(evaluatePostfix("4 2 * 3 +")); // 11.0
    }

    public static double evaluatePostfix(String expr) {
        Stack<Double> stack = new Stack<>();

        String[] tokens = expr.split(" ");

        for (String token : tokens) {

            if (token.matches("-?\\d+(\\.\\d+)?")) {
                // Number
                stack.push(Double.parseDouble(token));
            } else {
                // Operator
                double b = stack.pop();
                double a = stack.pop();

                switch (token) {
                    case "+":
                        stack.push(a + b);
                        break;

                    case "-":
                        stack.push(a - b);
                        break;

                    case "*":
                        stack.push(a * b);
                        break;

                    case "/":
                        stack.push(a / b);
                        break;

                    default:
                        throw new IllegalArgumentException("Invalid operator: " + token);
                }
            }
        }

        return stack.pop();
    }
}