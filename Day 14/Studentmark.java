
class calculator{
    int calctotal(int m1,int m2){
        return m1+m2;
    }
    int calctotal(int m1, int m2, int m3){
        return  m1+m2+m3;
    }
    double calctotal(double m1,double m2){
        return m1+m2;
    }
}
public class Studentmark {
    public static void main(String[] args) {
        calculator c1=new calculator();
        int total1 =c1.calctotal(90, 85);
        int avg1= total1 /2;
        System.out.println("total of 1: "+total1+" avg :" +avg1);
        int total2=c1.calctotal(90, 75, 81);
        int avg2=total2/3;
        System.out.println("total of 2: "+total2+" avg :" +avg2);
        double total3 =c1.calctotal(96.75, 87.23);
        double avg3= total3 /2;
        System.out.println("total of 3 "+total3+" avg :" +avg3);
    }
}
