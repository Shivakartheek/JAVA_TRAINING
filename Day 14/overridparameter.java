class payment{
    void pay(String mode,double amount){
        System.out.println("Paying "+amount+ "Via"+ mode);
    }
}
class upipayment extends payment{ 
    @Override
    void pay(String mode,double amount){
        System.out.println("Zero fee upi "+amount);
    }
}
public class overridparameter {
    public static void main(String[] args) {
        payment p=new upipayment();  // Dynamic dispatch
        p.pay("upi", 1200.50);
    }
}
