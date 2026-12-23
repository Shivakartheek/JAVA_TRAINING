import java.util.Scanner;
class Employee{
    String name;
    int employeeId;
    int salary;
    Employee(String n,int id,int s){
        name=n;
        employeeId=id;
        salary=s;
    }
}
class Manager extends Employee{
    int bonus;
    Manager(String n,int id,int s,int b){
        super(n,id,s);
        bonus=b;
    }
    int calculateTotalSalary(){
        return salary+bonus;
    }
    void display(){
        System.out.println("Employee Name: "+name);
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Salary: "+salary);
        System.out.println("Bonus: "+bonus);
        System.out.println("Total Salary: "+calculateTotalSalary());
    }

}
public class empdetails {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        int id=sc.nextInt();
        int salary=sc.nextInt();
        int bonus=sc.nextInt();
        Manager m=new Manager(name,id,salary,bonus);
        m.display();
        sc.close();
    }
}
