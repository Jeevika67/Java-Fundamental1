public class exceptionhandling {
    public static void main(String[] args){
        try{
            int a=10;
            int b=20;
            int result = a/b;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println(x:"Cannot divide by Zero");
        }
        System.out.println(x:"Program continues...");

    
}
