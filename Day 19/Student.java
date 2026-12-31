public class Student {
    public static <T,U> void display(T name,U mark){
        System.out.println("Name: "+ name);
        System.out.println("Mark: "+mark);
    }
    public static void main(String[] args) {
        display("Shiva",98);
        display("Ram",74);
    }
}
