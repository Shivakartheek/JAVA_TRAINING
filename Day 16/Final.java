public class Final {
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
        finally{
            System.out.println("final block.");
        }
        System.out.println("program completed.");
    }
}