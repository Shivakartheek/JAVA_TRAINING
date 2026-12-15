public class replacestring {
    public static void main(String[] args) {
        String str="Java Java Java";
        String result1 =str.replace("Java","python");
        String result2 =str.replaceFirst("Java","python");
        String result3 =str.replaceAll("Java","python");
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
    }
    
}
