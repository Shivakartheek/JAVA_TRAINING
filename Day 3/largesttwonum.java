import java.util .*;
public class largesttwonum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st num:");
        int num1=sc.nextInt();
        System.out.print("Enter 2nd num:");
        int num2=sc.nextInt();
        if(num1>num2){
            System.out.println("1st Number is greatest.");
        }
        else if(num1<num2){
            System.out.println("2nd Number is greatest.");
        }
        else{
            System.out.println("Both are equal.");
        }
        sc.close();
        
    }
    
}
