import java.util.*;
class Student{
    int id;
    String name;
    int mark;
    Student(int id, String name, int mark) {
    this.id = id;
    this.name = name;
    this.mark = mark;
    }
}
class namecomparator implements Comparator<Student>{
    public int compare(Student s1, Student s2){
        return s1.name.compareTo(s2.name);
    }

}
public class comparator {
    public static void main(String[] args) {
        ArrayList<Student> students1 = new ArrayList<>();
        students1.add(new Student(101, "Shiva", 98));
        students1.add(new Student(102, "Kavin", 85));
        students1.add(new Student(101, "Ram", 74));
        students1.add(new Student(101, "Vasanth", 93));
        students1.add(new Student(101, "siva", 87));
        

    }
}
