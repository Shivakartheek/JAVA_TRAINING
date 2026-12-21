class Student {
    private int mark=90;
    public void display(){
        System.out.println("Mark: "+mark);
    }
}
public class Main{
    public static void main(String[] args) {
        Student s1= new Student();
        s1.display();

    }
}
