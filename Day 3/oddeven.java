import java.util .*;
public class oddeven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("Nmber is even");
        }
        else{
            System.out.println("Nmber is odd");
        }
        sc.close();
    }
    
}
