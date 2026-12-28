public class exceptionhandle {
    public static void main(String[] args) {
        int a=10;
        int b=0;
        try{
            int sum=a/b;
            System.out.println(sum);
        }
        catch(ArithmeticException e){
            System.out.println("zero division error.");
        }
        System.out.println("program completed.");
    }
}
