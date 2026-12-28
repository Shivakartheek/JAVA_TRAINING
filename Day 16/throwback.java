public class throwback {
    public static void main(String[] args) {
        int age=15;
        try{
            if(age<18){
                throw new ArithmeticException("not eligible to vote");

            }
            System.out.println("eligible to vote.");
        }
        catch(ArithmeticException e){
            System.out.println("not eligible to vote .");
            System.out.println(e.getMessage());
        }
        System.out.println("program completed.");
    }
    
}
