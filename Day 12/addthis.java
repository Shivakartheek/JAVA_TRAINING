public class addthis {
    void add(){
        int a=10;
        int b=20;
        System.out.println(a+b);
    }
    void display(){
        System.out.println("calling add method:");
        this.add();
    }
    public static void main(String[] args) {
        addthis c1=new addthis();
        c1.display();
    }
}
