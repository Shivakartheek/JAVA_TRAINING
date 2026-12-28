public class orderexception {
    public static void main(String[] args) {
        int totalamt=5000;
        int quatity=0;
        try{
            System.out.println("Order process started");
            try{
                int price= totalamt/ quatity;
                System.out.println("price per item ="+price);

            }
            catch(ArithmeticException e){
                System.out.println("Error :Quantity cannot be zero.");
            }
            System.out.println("Order details checked be zero");
            int[] orderid={101,102,103};
            System.out.println("order id: "+orderid[5]);
        }
        catch(Exception e){
            System.out.println("Error :unable to process the order");
        }
        System.out.println("Application completed.");
    }
}
