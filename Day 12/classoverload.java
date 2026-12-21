public class classoverload {
    String name;
    int age;
    String dept;
    // constructor 1
    classoverload(){
        name="unknown";
        age=0;
        dept="not assigned";
    }
    // constructor 2 with 1 parameter
    classoverload(String n){
        name=n;
        age=20;
        dept="CSE";
    }
    // constructor 3 with 2 parameter
    classoverload(String n,int a){
        name=n;
        age=a;
        dept="AIDS";

    }
    // constructor 4 with 3 parameter
    classoverload(String n,int a,String d){
        name=n;
        age=a;
        dept=d;
    }
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);
        System.out.println("Student Department:"+dept);
    }
    public static void main(String[] args) {
        classoverload s1=new classoverload();
        classoverload s2=new classoverload("ABC");
        classoverload s3=new classoverload("DEF",20);
        classoverload s4=new classoverload("GHI",19,"AIDS");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
