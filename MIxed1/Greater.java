import java.util.*;

public class Greater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        int total = greaterNumber(n1, n2);
        System.out.println("Bigger = " + total);
        sc.close();
    }

    static int greaterNumber(int n1, int n2) {
        if (n2 > n1) {
            return n2;
        }
        return n1;
    }

}
