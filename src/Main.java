import java.util.Stack;

public class Main {

    public static void main(String[] args) {
        System.out.println("Expression: 1 2 + 3 *");
        System.out.println("Result: " + evaluatePostfix("1 2 + 3 *"));

        System.out.println("Expression: 5 1 2 + 4 * + 3 -");
        System.out.println("Result: " + evaluatePostfix("5 1 2 + 4 * + 3 -"));

        System.out.println("Expression: 2 3 + 4 *");
        System.out.println("Result: " + evaluatePostfix("2 3 + 4 *"));
    }

    public static double evaluatePostfix(String expr) {

        Stack<Double> stack = new Stack<Double>();

        String[] tokens = expr.split(" ");

        for (String token : tokens) {

            if (token.matches("-?\\d+(\\.\\d+)?")) {
                stack.push(Double.parseDouble(token));

            } else {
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
                }
            }
        }

        return stack.pop();
    }
}