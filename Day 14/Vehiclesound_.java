class vehicle{
    void start(){
        System.out.println(" vehilce Starts.");
    }
}
class car extends vehicle{
    @Override
    void start(){
        System.out.println(" Car Starts.");
    }
}
class bike extends vehicle{
    @Override
    void start(){
        System.out.println(" bike Starts.");
    }
}
class bus extends vehicle{
    @Override
    void start(){
        System.out.println(" bus Starts.");
    }
}
public class Vehiclesound_ {
    public static void main(String[] args) {
        vehicle v1=new car();
        v1.start();
        bike v2=new bike();
        v2.start();
        bus v3=new bus();
        v3.start();
    }
}
