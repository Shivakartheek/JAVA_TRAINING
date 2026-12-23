class calc{
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b,int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
    double add(int a,double b){
        return a+b;
    }
    double add(double b,int a){
        return a+b;
    }
}
public class overloading {
    public static void main(String[] args) {
        calc c1=new calc();
       System.out.println(c1.add(10,20));
       System.out.println(c1.add(10, 20, 30));
       System.out.println(c1.add(12.5,12.5));
       System.out.println(c1.add(12,12.5));
       System.out.println(c1.add(12.5,12));
    }
}
