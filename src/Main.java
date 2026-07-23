import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        String expression1 = "1 2 + 3 *";
        String expression2 = "10 2 /";
        String expression3 = "5 3 + 2 *";
        String expression4 = "20 5 - 3 /";

        System.out.println("=== POSTFIX EXPRESSION EVALUATOR ===");
        System.out.println();

        System.out.println("Expression: " + expression1);
        System.out.println("Result: " + evaluatePostfix(expression1));
        System.out.println();

        System.out.println("Expression: " + expression2);
        System.out.println("Result: " + evaluatePostfix(expression2));
        System.out.println();

        System.out.println("Expression: " + expression3);
        System.out.println("Result: " + evaluatePostfix(expression3));
        System.out.println();

        System.out.println("Expression: " + expression4);
        System.out.println("Result: " + evaluatePostfix(expression4));
    }

    public static double evaluatePostfix(String expr) {

        // Stack stores numbers while solving the expression
        Stack<Double> stack = new Stack<>();

        // Split the expression by spaces
        String[] tokens = expr.split(" ");

        // Read each token from left to right
        for (String token : tokens) {

            // Check if the token is an operator
            if (token.equals("+")
                    || token.equals("-")
                    || token.equals("*")
                    || token.equals("/")) {

                // Get the top two numbers from the stack
                double secondNumber = stack.pop();
                double firstNumber = stack.pop();

                double result = 0;

                // Perform the calculation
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

                // Put the result back into the stack
                stack.push(result);

            } else {

                // Convert the token to a number
                stack.push(Double.parseDouble(token));
            }
        }

        // Return the final result
        return stack.pop();
    }
}