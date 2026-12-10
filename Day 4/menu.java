import java.util.Scanner;
public class menu {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice;
        do { 
            System.out.println("-------------Menu-----------");
            System.out.println("1.Home");
            System.out.println("2.Profile");
            System.out.println("3.Settings");
            System.out.println("4.Contacts");
            System.out.println("5.Exit");
            choice=sc.nextInt();
        } while (choice!=0);
        System.out.println("Program Exited");
        sc.close();
    }
}
