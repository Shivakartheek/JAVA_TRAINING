import java.util.Scanner;
class InvalidMarksException extends Exception{
        InvalidMarksException(String message){
            super(message);
        }
}
public class Studmark {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter mark:");
        int mark=sc.nextInt();
        sc.close();
        try{
            if(mark<0 || mark>100){
                throw new InvalidMarksException("Invalid mark");
            }
            if(mark>34){
                System.out.println("pass");
            }
            System.out.println("Fail");
            
        }
        catch(InvalidMarksException e){
            System.out.println(e.getMessage());
        }
        sc.close();
        
    }
}
