import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        String expression = "1 2 + 3 *";

        double result = evaluatePostfix(expression);

        System.out.println("Postfix Expression: " + expression);
        System.out.println("Result: " + result);
    }

    public static double evaluatePostfix(String expr) {

        Stack<Double> stack = new Stack<>();

        String[] tokens = expr.split(" ");

        for (String token : tokens) {

            if (token.isEmpty()) {
                continue;
            }

            if (token.equals("+") ||
                token.equals("-") ||
                token.equals("*") ||
                token.equals("/")) {

                double secondNumber = stack.pop();
                double firstNumber = stack.pop();

                double result = 0;

                switch (token) {
                    case "+":
                        result = firstNumber + secondNumber;
                        break;

                    case "-":
                        result = firstNumber - secondNumber;
                        break;

                    case "*":
                        result = firstNumber * secondNumber;
                        break;

                    case "/":
                        result = firstNumber / secondNumber;
                        break;
                }

                stack.push(result);

            } else {
                stack.push(Double.parseDouble(token));
            }
        }

        return stack.pop();
    }
}