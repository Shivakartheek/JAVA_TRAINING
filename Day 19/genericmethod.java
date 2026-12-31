public class genericmethod {
    public static <T> void display(T Value){
        System.out.println("Value: "+ Value);

    }
    public static void main(String[] args) {
        display(100);
        display("java");
        display(25.26);
        display('A');
    }
}
