import java.util.Scanner;
public class proquantity {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the product quantity: ");
        int Quantity=sc.nextInt();
        if(Quantity<=0){
            throw new  IllegalArgumentException("quantity must be greater than  than 0");
            
        }
        System.out.println("Total price: "+ (Quantity*100));
    }
}
