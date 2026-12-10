import java.util.Scanner;
public class mark {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your mark:");
        int mark= sc.nextInt();
        if(mark>=35){
            System.out.println("PASS");
            if(mark>=85){
                System.out.println("DISTINCTION");
            }else{
                System.out.println("NOT AN DISTINCTION");
            }
        }else{
            System.out.println("FAIL");
        }
        sc.close();
    }
    
    
}
