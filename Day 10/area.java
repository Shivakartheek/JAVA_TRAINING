public class area {
    static int Area(int side){
        return (int)Math.pow(side,4);
    }
    static int Area(int l,int b){
        return l*b;
    }
    static double Area(double r){
        return 3.14*(r*r);
    }
    public static void main(String[] args) {
        int side=10;
        int length=30;
        int breadth=20;
        double radius=6;
        int areasq=Area(side);
        int arearec=Area(length,breadth);
        double areacircle=Area(radius);
        System.out.println("Area of square: "+areasq);
        System.out.println("Area of rectangle: "+arearec);
        System.out.println("Area of circle: "+areacircle);
    }
}

