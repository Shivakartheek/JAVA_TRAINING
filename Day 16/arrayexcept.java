public class arrayexcept {
    public static void main(String[] args) {
        int[] arr={10,20,30};
        try{
            int sum = 10/3;
            System.out.println(sum);
            System.out.println(arr[5]);
        }
        catch(ArithmeticException e){
            System.out.println("Zero division");
        }
        catch(ArrayIndexOutOfBoundsException a){
            System.out.println("invalid array position");
        }
        System.out.println("program completed.");
    }
}
