import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        System.out.println(evaluatePostfix("2 3 4 + * "));
    }

    public static double evaluatePostfix(String expr) {
        String[] exp = expr.split(" ");
        Stack<Integer> stack = new Stack<>();
        for(String e : exp){
            try{
                int n = Integer.parseInt(e);
                stack.push(n);
            }catch(NumberFormatException exception){
                int a = stack.pop();
                int b = stack.pop();

                if(e.equals("+")){
                    stack.push(a + b);
                }
                if(e.equals("-")){
                    stack.push(b-a);
                }
                if(e.equals("*")){
                    stack.push(a*b);
                }
                if(e.equals("/")){
                    stack.push(b/a);
                }
            }
        }
        
        return stack.pop();
    }
}