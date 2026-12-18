public class Main {
    static int calcarea(int l,int b){
        return  l*b;
    }
    public static void main(String[] args) {
        int length=30;
        int breadth=20;
        int area =calcarea(length, breadth);
        System.out.println("Area= :"+area);
    }
}
