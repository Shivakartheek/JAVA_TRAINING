import java.util .*;
public class posneg {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=sc.nextInt();
        if(num>0){
            System.out.println("Number is postive.");
        }
        else if(num==0){
            System.out.println("Number is zero.");
        }
        else{
            System.out.println("Number is negative.");
        }
        sc.close();

    }
    
}
