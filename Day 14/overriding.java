class animal{
    void sound(){
        System.out.println("Animal is a Sound ");
    }
}
class dog extends animal{
    @Override
    void sound(){
        System.out.println("Dog makes sound");

    }
}
class cat extends animal{
    @Override
    void sound(){
        System.out.println("Cat makes sound");
    }
}
public class overriding {
    public static void main(String[] args) {
        dog d=new dog();
        cat c=new cat();
        d.sound();
        c.sound();
    }
    
}
