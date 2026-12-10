import java.util .*;
public class vote {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter age:");
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("You are allowed for voiting.");
        }
        else{
            System.out.println("You are not allowed to vote.");

        }
        sc.close();
        
    }
}
