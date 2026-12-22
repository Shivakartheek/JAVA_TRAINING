class Employee{
    int EmpId;
    String name;
    int salary;
    void display(){
        System.out.println(EmpId);
        System.out.println(name);
        System.out.println(salary);
    }
}
class developer extends Employee{
    developer(){
        name="Shiva";
        EmpId=1234;
        salary=30000;
    }
}
class manager extends Employee{
    manager(){
        name="Ram";
        EmpId=4321;
        salary=50000;
    }
}
public class inheritence {
    public static void main(String[] args) {
        developer d= new developer();
        manager m=new manager();
        System.out.println("Developer details .:");
        d.display();
        System.out.println("Manager details .:");
        m.display();
    }
}
