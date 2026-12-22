class animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class dog extends animal{
    void bark(){
        System.out.println("Dog is barking");
    }
}
class cat extends animal{
    void meow(){
        System.out.println("Cat is meowing ");
    }
}
public class hierarchial {
    public static void main(String[] args) {
        dog d=new dog();
        cat c=new cat();
        d.eat();
        d.bark();
        c.eat();
        c.meow();
        //c.bark(); this was not executed.
        
    }
}
