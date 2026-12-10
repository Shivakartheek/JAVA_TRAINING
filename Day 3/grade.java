import java.util .*;
public class grade {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your mark:");
        int m= sc.nextInt();
        if(m>=90 && m<=100){
            System.out.println("Grade A");
        }
        else if(m>=80){
            System.out.println("Grade B");

        }
        else if(m>=70){
            System.out.println("Grade c");
            
        }
        else if(m>=60){
            System.out.println("Grade D");
            
        }
        else if(m<60 && m>=0){
            System.out.println("FAIL");
            
        }
        else{
            System.out.println("Enter the valid mark.");
        }
    }
    
}
