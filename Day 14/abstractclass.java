abstract class vehicle {
    void start(){
        System.out.println("vehicle start");
    }
}
class car extends vehicle{
    void drive(){
        System.out.println("car is moving");
    }
}
public class abstractclass {
    public static void main(String[] args) {
        car c=new car();
        c.start();
        c.drive();   
    }
}
