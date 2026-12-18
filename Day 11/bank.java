public class bank {
    int accNO;
    String name;
    long balance;
    void display(){
        System.out.println("Account number: "+accNO);
        System.out.println("Account holder's Name : "+name);
        System.out.println("Balance: "+balance);

    }
    public static void main(String[] args) {
        bank c1=new bank();
        c1.accNO=120123;
        c1.balance=300000L;
        c1.name="Shiva";
        bank c2=new bank();
        c2.accNO=120143;
        c2.name="Ram";
        c2.balance=10000854L;
        c1.display();
        c2.display();
    }
}
