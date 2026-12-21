public class parconstructorthis {
    String name;
    int age;
    parconstructorthis(String name,int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);
    }
    public static void main(String[] args) {
        parconstructorthis s1=new parconstructorthis("ABC",19);
        parconstructorthis s2=new parconstructorthis("Shiva",20);
        s1.display();
        s2.display();
        
    }
}
