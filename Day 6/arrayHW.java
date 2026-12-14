import java.util.Scanner;
public class arrayHW {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        //insertion
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {   
            arr[i] = sc.nextInt();
        }
        System.out.println("After Insertion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        // Updation
        arr[2] = 35;
        System.out.println("\nAfter Updation:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        // Deletion
        System.out.print("\nEnter the position to delete: ");
        int pos = sc.nextInt();
        for (int i = pos; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        n--;
        System.out.println("\nAfter Deletion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        // Searching
        System.out.print("\nEnter the element to search: ");
        int key = sc.nextInt();
        System.out.println("\nSearching: " + key);
        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                System.out.println("Found at index: " + i);
                break;
            }
        }
        sc.close();
    }
}
