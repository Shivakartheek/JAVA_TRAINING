import java.util.Arrays;
public class defaultvalue {
    public static void main(String[] args) {
        int[] a= new int[3];
        float[] b=new float[3];
        double[] c=new double[3];
        long[] d=new long[3];
        String[] e=new String[3];
        boolean[] f=new boolean[3];
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(c));
        System.out.println(Arrays.toString(d));
        System.out.println(Arrays.toString(e));
        System.out.println(Arrays.toString(f));
        System.out.println(f[1]);
    }
}
