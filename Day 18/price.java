import java.util.TreeSet;

public class price {
    public static void main(String[] args) {
        TreeSet<Integer> Price=new TreeSet<>();
        Price.add(120);
        Price.add(95);
        Price.add(250);
        Price.add(540);
        Price.add(449);
        Price.add(144);
        Price.add(25);
        System.out.println("Prices: "+Price);
        System.out.println("price in descending order:"+Price.descendingSet());
        System.out.println("Largest element: "+Price.last());
        System.out.println("Smallest element: "+Price.first());
    }
}
