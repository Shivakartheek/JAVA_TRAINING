import java.util.ArrayList;
import java.util.Collections;

public class collectionsort {
    public static void main(String[] args) {
        ArrayList<Integer> marks=new ArrayList<>();
        marks.add(85);
        marks.add(78);
        marks.add(82);
        marks.add(96);
        marks.add(77);
        System.out.println("before sorting:");
        System.out.println(marks);
        Collections.sort(marks);
        System.out.println("Ascending order:");
        System.out.println(marks);
        System.out.println("descending order:");
        Collections.sort(marks,Collections.reverseOrder());
        System.out.println(marks);
    }
}
