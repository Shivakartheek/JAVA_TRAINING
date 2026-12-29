import java.util.*;
public class City{
    public static void main(String[] args) {
        ArrayList<String> city = new ArrayList<>();
        city.add("Coimbatore");
        city.add("Chennai");
        city.add("Trichy");
        city.add("Karur");
        city.add("Madurai");

        System.out.println("City names: " +city);
        System.out.println("Total city counts: " + city.size());
        
    }
}