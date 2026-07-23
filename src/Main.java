import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        String expression = "1 2 + 3 *";

        double result = evaluatePostfix(expression);

        System.out.println("Postfix expression: " + expression);
        System.out.println("Result: " + result);
    }

    public static double evaluatePostfix(String expr) {

        Stack<Double> stack = new Stack<>();

        String[] tokens = expr.trim().split("\\s+");

        for (String token : tokens) {

            if (token.equals("+") || token.equals("-") ||
                token.equals("*") || token.equals("/")) {

                double second = stack.pop();
                double first = stack.pop();

                switch (token) {
                    case "+":
                        stack.push(first + second);
                        break;

                    case "-":
                        stack.push(first - second);
                        break;

                    case "*":
                        stack.push(first * second);
                        break;

                    case "/":
                        stack.push(first / second);
                        break;
                }

            } else {

                stack.push(Double.parseDouble(token));

            }
        }

        return stack.pop();
    }
}