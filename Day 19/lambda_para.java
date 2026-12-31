import java.util.function.Consumer;

public class lambda_para {
    public static void main(String[] args) {
        Consumer<String> display=name ->{
            System.out.println("name: "+name);
        };
        display.accept("Shiva");
    }
}
