class box<t>{
    t val;
    box(t val){
        this.val=val;

    }
    void display(){
        System.out.println("Value: "+val);
    }
}
public class genericlass {
    public static void main(String[] args) {
        box<Integer> I=new box<>(25);
        box<String> S=new box<>("Shiva");
        box<Double> d=new box<>(25.235);
        I.display();
        S.display();
        d.display();
    }
}
