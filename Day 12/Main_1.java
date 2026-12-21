class Bankaccount {
    private double balance;
    public void deposit(double amt){
        if(amt>0){
            balance+=amt;
            System.out.println("Amount deposited: "+amt);
        }else{
            System.out.println("Invalid deposit amount.");
        }
        displaybalance();
    }
    public void withdraw(double amt){
        if(amt>0 && amt<=balance){
            balance-=amt;
            System.out.println("Amount withdrawed: "+ amt);
        }else{
            System.out.println("Insufficient balance.");
        }
        displaybalance();
    }
    public void displaybalance(){
        System.out.println("Current balance: "+balance);
    }
}
public class Main_1{
    public static void main(String[] args) {
        Bankaccount acc=new Bankaccount();
        acc.deposit(5000);
        acc.withdraw(3000);
        acc.displaybalance();
    }
}
