import java.util.Stack;

public class Main {

    public static double evaluate(String expression) {

        Stack<Double> stack = new Stack<>();

        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {

            if (isOperator(token)) {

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

    public static boolean isOperator(String token) {

        return token.equals("+")
                || token.equals("-")
                || token.equals("*")
                || token.equals("/");
    }

    public static void main(String[] args) {

        String expression;

        if (args.length > 0) {
            expression = String.join(" ", args);
        } else {
            expression = "1 2 + 3 *";
        }

        double result = evaluate(expression);

        System.out.println("Postfix expression: " + expression);
        System.out.println("Result: " + result);
    }
}