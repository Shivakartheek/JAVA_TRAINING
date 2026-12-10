import java.util .*;
public class bill {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.print("Enter the purchase amount:");
      float amt=sc.nextFloat();
      System.out.print("Enter membership type(REGULAR/PERMIUM): ");
      String membership=sc.next();
      if(amt>=5000){
        if("PERMIUM".equals(membership)){
            amt-=amt*0.2;
            System.out.println("discount was 20%");
            
        }
        if("REGULAR".equals(membership)){
            amt-=amt*0.1;
            System.out.println("discount was 10%");
        }
      }
      else{
        if(amt>=2000){
            amt-=amt*0.05;
            System.out.println("discount was 5%");

        }
      }
      System.out.println("THE final bill amount: "+ amt);

    }
    
}
