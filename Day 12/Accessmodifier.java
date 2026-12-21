class employee{
    private int salary=150000;
    int age=20;
    protected String dept="IT";
    public String name="Shiva";
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(salary);
    }
}
public class Accessmodifier {
    public static void main(String[] args) {
        employee e=new employee();
        e.display();
        System.out.println("Name: "+e.name);
        System.out.println("Age: "+e.age);
        System.out.println("Dept: "+e.dept);
        
    }
}
