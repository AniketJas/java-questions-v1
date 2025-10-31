package Functions;

import java.util.*;

public class Sum {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Sum = " + calculateSum(a, b));

        sc.close();
    }

    public static int calculateSum(int a, int b) {
        return a + b;
    }
}
