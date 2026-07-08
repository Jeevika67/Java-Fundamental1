import java.util.Stack;
public class stack1{
    public static void main(String[]args){
        Stack<Integer> Stack = new Stack<>();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        System.out.println("Stack"+stack);
        System.out.println("pop:" +stack.pop());
        System.out.println("size:" +stack.size());
        System.out.println("peek:" +stack.peek());
        System.out.println("empty:" +stack.isEmpty());
    }
}   
