interface Student{
    void studying();
}
interface employee{
    void work();

}
class person implements Student,employee{
    public void studying(){
        System.out.println("Student is studying");
    }
    public void work(){
        System.out.println("empolyee is working.");
    }
}
public class personinterface {
    public static void main(String[] args) {
        person p1=new person();
        p1.studying();
        p1.work();
    }
    
}
