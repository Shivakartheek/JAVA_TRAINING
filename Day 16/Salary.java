import java.util.Scanner;
public class Salary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter  salary: ");
        int salary=sc.nextInt();
        System.out.print("Enter bouns: ");
        int bouns=sc.nextInt();
        try{
            int check=salary/bouns;
            System.out.println("total salary= "+(salary+bouns));
        }
        catch(ArithmeticException e){
            System.out.println("Error");
        }
        System.out.println("program completed.");
        sc.close();
    }
}
