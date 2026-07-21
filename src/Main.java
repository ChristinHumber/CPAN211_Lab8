import java.util.Stack;

public class Main {
    public static void main(String[] args) {
    	String expression = "1 2 + 3 *";
    	System.out.println("Result: " + evaluatePostfix(expression));
    }

    public static double evaluatePostfix(String expr) {
        Stack<Double> stack = new Stack<>();
        
        for (String token : expr.split(" ")) {
        	try {
        		stack.push(Double.parseDouble(token));
        	} catch (NumberFormatException e) {
        		double b = stack.pop();
        		double a = stack.pop();
        		
        		if (token.equals("+")) {
        			stack.push(a + b);
        		}
        		if (token.equals("-")) {
        			stack.push(a - b);
        		}
        		if (token.equals("*")) {
        			stack.push(a * b);
        		}
        		if (token.equals("/")) {
        			stack.push(a / b);
        		}
        	}
        }
        return stack.pop();
    }
}