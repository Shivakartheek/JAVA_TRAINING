import java.util.*;
public class hashset {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        HashSet<String> course=new HashSet<>();
        course.add("python");
        course.add("C++");
        course.add("Java");
        course.add("Rust");
        course.add("python");
        
        System.out.println("course :"+course);
        System.out.print("Enter course to check:");
        String sub=sc.next();
        System.out.println(course.contains(sub));
        course.remove("C++");
        System.out.println("course after remove:"+course);
        System.out.println("total no of course: "+course.size());
        sc.close();
        System.out.println("course after remove:"+course);
        System.out.println("course after remove:"+course);
        System.out.println("course after remove:"+course);
    }
}
