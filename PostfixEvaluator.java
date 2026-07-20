import java.util.Stack;

public class PostfixEvaluator {

    public static int evaluatePostfix(String expression) {

        Stack<Integer> stack = new Stack<>();

        // Split expression by spaces
        String[] tokens = expression.split(" ");

        for (String token : tokens) {

            // If number, push into stack
            if (token.matches("-?\\d+")) {

                stack.push(Integer.parseInt(token));

            } else {

                // Operator found
                int num2 = stack.pop();
                int num1 = stack.pop();

                int result = 0;

                switch (token) {

                    case "+":
                        result = num1 + num2;
                        break;

                    case "-":
                        result = num1 - num2;
                        break;

                    case "*":
                        result = num1 * num2;
                        break;

                    case "/":
                        result = num1 / num2;
                        break;
                }

                // Push result back
                stack.push(result);
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        String expression = "1 2 + 3 *";

        int answer = evaluatePostfix(expression);

        System.out.println("Expression: " + expression);
        System.out.println("Result: " + answer);
    }
}