class shape{
    double calculatearea(){
        System.out.println("aArea of the shape");
        return 0;
    }
}
class circle extends shape{
    double radius;
    circle(double r){
        radius=r;
    }
    @Override
    double calculatearea(){
        double area=3.14*radius*radius;
        System.out.println("Area  of circle: "+area);
        return area;
    }
}
class rectangle extends shape{
    double l,b;
    rectangle(double l,double b){
        this.l=l;
        this.b=b;

    }
    @Override
    double calculatearea(){
        double area=l*b;
        System.out.println("Area  of Rectangle: "+area);
        return area;
    }
}
class triangle extends shape{
    double b,h;
    triangle(double b,double h){
        this.b=b;
        this.h=h;
    }
    @Override
    double calculatearea(){
        double area=0.5*b*h;
        System.out.println("Area  of Triangle: "+area);
        return area;
    }
}
public class Shaparea {
   public static void main(String[] args) {
    shape s;
    s=new circle(7);
    double cirarea=s.calculatearea();
    s=new rectangle(50, 5);
    double recarea=s.calculatearea();
    s=new triangle(8, 6);
    double triarea=s.calculatearea();
    if(cirarea>recarea && cirarea>triarea){
        System.out.println("area of circle is largest: "+cirarea);
    }
    else if(recarea>cirarea && recarea>triarea){
         System.out.println("area of rectangle is largest: "+recarea);
    }
    else{
        System.out.println("area of triangle is largest: "+triarea);
    }
   }
}
