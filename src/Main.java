import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        String expression = "1 2 + 3 *";
        double result = evaluatePostfix(expression);
        System.out.println("Expression: " + expression);
        System.out.println("Result: " + result);
    }

    public static double evaluatePostfix(String expr) {
        // TODO: Implement this method
        Stack<Double> stack = new Stack<>();
        
        for (int index = 0; index < expr.length(); index++) {
            char currentcharacter = expr.charAt(index);
            
            if (currentcharacter == ' ') {
                continue;
            }
            
            if (currentcharacter == '+' || currentcharacter == '-' || currentcharacter == '*' || currentcharacter == '/') {
                double secondnumber = stack.pop();
                double firstnumber = stack.pop();
                
                if (currentcharacter == '+') {
                    stack.push(firstnumber + secondnumber);
                } else if (currentcharacter == '-') {
                    stack.push(firstnumber - secondnumber);
                } else if (currentcharacter == '*') {
                    stack.push(firstnumber * secondnumber);
                } else if (currentcharacter == '/') {
                    stack.push(firstnumber / secondnumber);
                }
            } else {
                double number = 0;
                while (index < expr.length() && expr.charAt(index) >= '0' && expr.charAt(index) <= '9') {
                    number = number * 10 + (expr.charAt(index) - '0');
                    index++;
                }
                index--;
                stack.push(number);
            }
        }
        
        return stack.pop();
    }
}