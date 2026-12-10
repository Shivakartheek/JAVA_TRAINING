import java.util .*;
public class voteeligible {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter age:");
        int age=sc.nextInt();
        System.out.print("Enter Citizen:");
        String ct=sc.next();
        if(age>=18){
            if("INDIAN".equals(ct)){
                System.out.println("Yor are eligible for vote.");

            }else{
                System.out.println("Yor are  not eligible for vote.");
            }
        }
        else{
            System.out.println("Yor are  not eligible for vote.");
        }
        sc.close();
        
    }
    
}
