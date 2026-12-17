public class Student {
    String name;
    int rollno;
    //static method
    static void displaycollege(){
        System.out.println("NGP IT");
    }
    //instance
    void displaydetail(){
        System.out.println("Name:"+name);
        System.out.println("Roll No.:"+rollno);
    } 
    public static void main(String[] args) {
        Student.displaycollege();
        Student s1 =new Student();
        s1.name="abc";
        s1.rollno=1234;
        s1.displaydetail();
        Student s2 =new Student();
        s2.name="Shiva";
        s2.rollno=90;
        s2.displaydetail();
        }
}

