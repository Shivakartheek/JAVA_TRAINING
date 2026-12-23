abstract class payment{
    String Mode;
    payment(String Mode){
        this.Mode=Mode;
    }
    abstract void makepay();
}
class UPI extends payment{
    UPI(){
        super("UPI");
    }
    @Override
    void makepay(){
        System.out.println(Mode+"  Mode:");
        System.out.println("Payment Successfully Completed");
    }
}
class CREDITCARD extends payment{
    CREDITCARD(){
        super("CREDIT CARD");
    }
    @Override
    void makepay(){
        System.out.println(Mode+"  Mode:");
        System.out.println("Payment Successfully Completed");
    }
}
class NETBANKING extends payment{
    NETBANKING(){
        super("NET BANKING");
    }
    @Override
    void makepay(){
        System.out.println(Mode+"  Mode:");
        System.out.println("Payment Successfully Completed");
    }
}
public class onlinepayment {
    public static void main(String[] args) {
        payment p1=new UPI();
        payment p2=new CREDITCARD();
        payment p3= new NETBANKING();
        p1.makepay();
        p2.makepay();
        p3.makepay();
    }
}