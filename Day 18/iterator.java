import java.util.ArrayList;
import java.util.Iterator;

public class iterator {
    public static void main(String[] args) {
        ArrayList<String> students=new ArrayList<>();
        students.add("Shiva");
        students.add("Ram");
        students.add("kavin");
        students.add("priya");
        Iterator<String> itr=students.iterator();
        while(itr.hasNext()){
            String name=itr.next();
            if(name.equals("kavin")){
                itr.remove();
            }
        }
        System.out.println("Updated Students: "+students);
    }
}
