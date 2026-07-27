import java.util.Stack;

public class Main {

    public static double evaluatePostfix(String expr) {
        
        String[] tokens = expr.split(" ");

        Stack<Double> stack = new Stack<>();
        for (String token : tokens) {
            

            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
              
                double right = stack.pop(); // popped first 
                double left = stack.pop(); // popped second 

                double result = 0.0;
                switch (token) {
                    case "+":
                        result = left + right;
                        break;
                    case "-":
                        result = left - right;
                        break;
                    case "*":
                        result = left * right;
                        break;
                    case "/":
                        result = left / right;
                        break;
                }
                stack.push(result);

            } else {
                
                stack.push(Double.parseDouble(token));
            }
        }
        return stack.pop();

    }

    public static void main(String[] args) {
        double result = evaluatePostfix("1 2 + 3 *");
        System.out.println(result);

    }

}