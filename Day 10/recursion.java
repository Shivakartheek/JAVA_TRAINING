public class recursion {
    static void display(int n){
        if(n==0){
            return;
        }
        System.out.print(n+" ");
        display(n-1);
    }
    public static void main(String[] args) {
        display(10);
    }
}
