import java.util.*;
public class Average_String {
    public static void main(String[] args) {
       
       Scanner sc = new Scanner(System.in);
       String input = sc.nextLine();
       String[] numbers = input.split(" ");

       List<Integer> ValidNumbers = new ArrayList<>();
       boolean hasInvalidInputs = false;

       for (String num : numbers) {
          try {
              ValidNumbers.add(Integer.parseInt(num));
          } catch (NumberFormatException a) {
              hasInvalidInputs = true;
          }
        }  

       if (ValidNumbers.isEmpty()) {
          System.out.println("No valid integers to calculate average");
       } else {
          double sum = 0;
          for (int number : ValidNumbers) {                                                                                      
              sum += number;
          }
          double average = sum / ValidNumbers.size();
          System.out.println("Sum: " + sum);
          System.out.println("Average: " + average);
        }
    }
}

