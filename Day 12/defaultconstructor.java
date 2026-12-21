public class defaultconstructor {
    String name;
    int age;
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);
    }
    public static void main(String[] args) {
        defaultconstructor s1=new defaultconstructor();
        s1.display();
    }
}
