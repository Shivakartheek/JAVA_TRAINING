
class employee{
    void calcbouns(double salary){
        System.out.println("employee bouns.");
    }
}
class manager extends employee{
    @Override
    void calcbouns(double salary){
        double bouns=salary*15/100;
        System.out.println("employee salary: "+salary);
        System.out.println("Manager bouns : "+ bouns);
        System.out.println("employee total salary.:  "+ (salary+bouns));
    }

}
public class employeebouns {
    public static void main(String[] args) {
        manager m=new manager();
        m.calcbouns(30000);
    }
}
