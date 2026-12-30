import java.util.ArrayList;
import java.util.ListIterator;

public class subjectname {
    public static void main(String[] args) {
        ArrayList<String> Subjects=new ArrayList<>();
        Subjects.add("Python");
        Subjects.add("C++");
        Subjects.add("Java");
        Subjects.add("Rust");
        Subjects.add("Java Script");
        ListIterator<String> itr=Subjects.listIterator();
        System.out.println("Subject in Forward Direction:");
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        System.out.println("Subject in backward Direction:");
        while(itr.hasPrevious()){
            System.out.println(itr.previous());
        }
    }
}
