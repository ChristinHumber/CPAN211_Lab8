import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        // Check if the user entered an expression
        if (args.length == 0) {
            System.out.println("Please enter a postfix expression.");
            return;
        }

        // Get the postfix expression from command line
        String expression = args[0];

        try {
            int result = evaluatePostfix(expression);

            System.out.println("Expression: " + expression);
            System.out.println("Result: " + result);

        } catch (Exception e) {
            System.out.println("Invalid postfix expression.");
        }
    }

    public static int evaluatePostfix(String expression) {

        // Stack stores the numbers
        Stack<Integer> stack = new Stack<>();

        // Split expression by spaces
        String[] tokens = expression.split(" ");

        // Read each token
        for (String token : tokens) {

            // If token is an operator
            if (token.equals("+") ||
                token.equals("-") ||
                token.equals("*") ||
                token.equals("/")) {

                // Get the top two numbers
                int second = stack.pop();
                int first = stack.pop();

                int result = 0;

                // Perform the operation
                if (token.equals("+")) {
                    result = first + second;
                }
                else if (token.equals("-")) {
                    result = first - second;
                }
                else if (token.equals("*")) {
                    result = first * second;
                }
                else if (token.equals("/")) {
                    result = first / second;
                }

                // Push result back into stack
                stack.push(result);
            }
            else {

                // Convert operand to integer and push it
                stack.push(Integer.parseInt(token));
            }
        }

        // Final answer is at the top of the stack
        return stack.pop();
    }
}