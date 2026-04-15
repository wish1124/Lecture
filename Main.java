import java.util.List;

public class Main {

    public static void main(String[] args) {
        int a = 3;
        int b = 2;
        b = a;
        b = 100;
        System.out.println(a);

        int[] c = {3};
        int[] d = {2};
        c = d;
        d[0] = 100;
        System.out.println(c[0]);

    }
}