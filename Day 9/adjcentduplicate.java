import java.util.Scanner;
public class adjcentduplicate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the string:");
        String a=sc.nextLine();
        StringBuilder s=new StringBuilder(a);
        for(int i=0;i<s.length();i++){
            for(int j=i+1; j<s.length();j++){
                if(s.charAt(i)== s.charAt(j)){
                s.delete(i,j+1);
                }
            }
        }
        System.out.println(s);
        sc.close();
    }
}
