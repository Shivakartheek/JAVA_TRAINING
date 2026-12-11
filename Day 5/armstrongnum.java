import java.util.Scanner;
public class armstrongnum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number:");
        int num=sc.nextInt();
        int temp=num;
        int count=0;
        int sum=0;
        int orginal=num;
        while(temp>0){
            temp/=10;
            count++;
        }
        while(num>0){
            int digit=num%10;
            sum=sum+ (int)Math.pow(digit,count);
            num=num/10;
        }
        if(sum==orginal){
            System.out.println(orginal+" is an Armstrong number.");

        }
        else{
            System.out.println(orginal+" is not an Armstrong number.");
        }
    }
}
