import java.util.*;
public class Employee_List {
    public static void main(String[] args) {
        ArrayList<Double> salary = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of salary: ");
        int n = sc.nextInt();
        double sal;
        for(int i=0;i<n;i++){
            sal = sc.nextDouble();
            salary.add(sal);
        }
        System.out.println("Salaries: "+salary);
        System.out.println("Total number of salaries: "+salary.size());
        System.out.println(salary.contains(25000.0));
        salary.set(2,45000.0);
        System.out.println("After Updating a salary of an employee: "+salary);
        sc.close();
    }
}
