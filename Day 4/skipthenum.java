public class skipthenum {
    public static void main(String[] args){
        int n=30;
        for(int i=1;i<=30;i++){
            if(i%5==0){
                continue;
            }
            System.out.println(i);
        }
    }
}