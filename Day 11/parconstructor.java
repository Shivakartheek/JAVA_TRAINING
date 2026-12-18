public class parconstructor {
    String name;
    int age;
    parconstructor(String n,int a){
        name=n;
        age=a;
    }
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);
    }
    public static void main(String[] args) {
        parconstructor s1=new parconstructor("ABC",19);
        parconstructor s2=new parconstructor("Shiva",20);
        s1.display();
        s2.display();
    }
}
