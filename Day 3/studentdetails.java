import java.util.Scanner;
public class studentdetails {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your name:");
        String name= sc.nextLine();
        System.out.print("Enter age:");
        int age=sc.nextInt();
        System.out.print("Enter CGPA:");
        float cgpa=sc.nextFloat();
        System.out.print("Enter moblieNO:");
        long moblie=sc.nextLong();
        System.out.println("YOUE DETAILS:");
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("CGPA: "+cgpa);
        System.out.println("MobileNo: "+moblie);
        sc.close();
    }
}
