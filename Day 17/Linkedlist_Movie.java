import java.util.*;
public class Linkedlist_Movie {
    public static void main(String[] args) {
        LinkedList<String> movies = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of movies: ");
        int n = sc.nextInt();
        System.out.println("Enter movie names: ");
        for(int i=0;i<n;i++){
            String movie = sc.next();
            movies.add(movie);
    

        }
        System.out.println("Movies: "+movies);
        movies.addFirst("Leo");
        System.out.println("After adding a movie at the beginning: "+movies);
        movies.addLast("Beast");
        System.out.println("After adding a movie at the end: "+movies);
        System.out.println(movies.peek());
        System.out.println(movies.poll());
        movies.remove("Beast");
        System.out.println("After removing:"+ movies);
        System.out.println(movies.contains("Leo"));
        System.out.println(movies.size());
        System.out.println(movies);
        sc.close();
    }
}
