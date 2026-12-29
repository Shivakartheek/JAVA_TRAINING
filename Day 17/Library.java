import java.util.Scanner;

class BooksNotAvailableException extends Exception {
    BooksNotAvailableException(String message) {
        super(message);
    }
}

public class Library {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int availableBooks = 30;

        try {
            System.out.print("Enter number of books required: ");
            int quantity = sc.nextInt();

            if (quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than zero");
            }

            if (quantity > availableBooks) {
                throw new BooksNotAvailableException("Books are not available");
            }

            availableBooks = availableBooks - quantity;

            System.out.println("Books borrowed successfully!");
            System.out.println("Remaining books: " + availableBooks);
        }

        catch (BooksNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        
    }
}

