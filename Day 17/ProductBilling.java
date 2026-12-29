import java.util.Scanner;
import java.util.InputMismatchException;

public class ProductBilling {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter product price: ");
            double price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            if (price <= 0) {
                throw new Exception("Product price must be greater than zero");
            }

            if (quantity < 0) {
                throw new Exception("Quantity cannot be negative");
            }

            if (quantity == 0) {
                System.out.println("Please select at least one product!");
            }
            else {
                double total = price * quantity;
                System.out.println("Total Amount: " + total);
            }
        }

        catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter numbers only.");
        }

        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        
    }
}
