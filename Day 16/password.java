import java.util.Scanner;
public class password {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter password: ");
        String Password=sc.next();
        if(Password.length()<8){
            throw new IllegalArgumentException("Password must contain at least 8 character.");
        }
        System.out.println("Password Accepted.");
    }
}
