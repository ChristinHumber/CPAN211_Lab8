import java.util.Stack;

public class Main {
    public static void main(String[] args) {

    }

    public static double evaluatePostfix(String expr) {
   Stack<Double> stack = new Stack<>();

        String[] tokens = expr.split(" ");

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