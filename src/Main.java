import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Please provide a postfix expression.");
            return;
        }

        String expression = args[0];

        double result = evaluatePostfix(expression);

        System.out.println(result);
    }

    public static double evaluatePostfix(String expr) {

        Stack<Double> stack = new Stack<>();

        String[] tokens = expr.split(" ");

        for (String token : tokens) {

            if (token.equals("+")) {

                double num2 = stack.pop();
                double num1 = stack.pop();
                stack.push(num1 + num2);

            } else if (token.equals("-")) {

                double num2 = stack.pop();
                double num1 = stack.pop();
                stack.push(num1 - num2);

            } else if (token.equals("*")) {

                double num2 = stack.pop();
                double num1 = stack.pop();
                stack.push(num1 * num2);

            } else if (token.equals("/")) {

                double num2 = stack.pop();
                double num1 = stack.pop();
                stack.push(num1 / num2);

            } else {

                stack.push(Double.parseDouble(token));
            }
        }

        return stack.pop();
    }
}