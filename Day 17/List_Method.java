import java.util.*;
public class List_Method{
    public static void main(String[] args) {
        List<String> product = new ArrayList<>();
        product.add("Apple");
        product.add("Milk");
        product.add("Bread");
        product.add("Sugar");
        product.add("Salt");
        product.add("Garlic");

        System.out.println("Products: " +product);
        product.set(1,"Curd");
        System.out.println("Updated product: "+product );
        boolean check = product.contains("Salt");
        System.out.println("Is 5th product is present: "+check);
        product.remove(3);
        System.out.println("Final list: "+product);
        
    }
}