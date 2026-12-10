import java.util .*;
public class lagrestthreenum {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter number 1:");
        int n1=sc.nextInt();
        System.out.println("Enter number 2:");
        int n2=sc.nextInt();
        System.out.println("Enter number 3:");
        int n3=sc.nextInt();
        
        if(n1>n2){
            if(n1>n3){
                
                System.out.println(n1+ "1st number was lagest");
            }
        }
        else if (n2>n1){
            if(n2>n3){
                System.out.println(n2+ "2nd number was lagest");
            }
        }
        if(n3>n1){
            if(n3>n2){
                System.out.println(n3+ "3rd number was lagest");
            }
        }
        else{
            System.out.println("enter a valid number");
        }
        sc.close();
    }
    
}
