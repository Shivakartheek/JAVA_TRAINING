import java.util.Scanner;
public class THROWS {
    static void checkage(int age ) throws Exception{
        if(age<18){
            throw new Exception("not eligible.");

        }
        System.out.println("eligible for registeration");
    } 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter age: ");
        int age=sc.nextInt();
        try{
            checkage(age);
        }
        catch(Exception e){
            System.out.println("Error");
            System.out.println(e.getMessage());
        }
        sc.close();

    }
}
