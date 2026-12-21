public class thismethod {
    String name="ABC";
    void display(){
        System.out.println(name);

    }
    void show(thismethod s){
        s.display();
    }
    void calldisplay(){
        show(this);
    }
    public static void main(String[] args) {
        thismethod s1=new thismethod();
        s1.calldisplay();
        thismethod s2=new thismethod();
        s2.name="Shiva";
        s2.calldisplay();
    }
}