abstract class vehicle{
    String brand;
    void start(){
        System.out.println("Vehicle Strated.");
    }
    abstract void fuelType();
}
class car extends vehicle{
    void fuelType(){
        System.out.println("car petrol");
    }
}
class bike extends vehicle{
    void fuelType(){
        System.out.println("petrol");
    }
}
public class Main {
    public static void main(String[] args) {
        vehicle c=new car();
        vehicle b=new bike();
        c.start();
        c.fuelType();
        System.out.println();
        b.start();
        b.fuelType();
    }
}
