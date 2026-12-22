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
class puppy extends dog{
    void jump(){
        System.out.println("puppy is running");
    }
}
public class multilevel {
    public static void main(String[] args) {
        puppy p=new puppy();
        p.jump();
        p.bark();
        p.eat();
    }  
}
