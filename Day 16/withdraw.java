import java.util.Scanner;
public class withdraw {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a balance:");
        int bal=sc.nextInt();
        System.out.print("Enter with withdrawal amt:");
        int amt=sc.nextInt();
        try{
            if(amt>bal || amt<=0){
                throw new IllegalArgumentException("Inalid withdrawal amt.");
            }
            System.out.println("remaining balance :"+ (bal-amt));
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Thank you !");
        }
    }
}
