package Functions;

import java.util.*;

public class Multiply {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Product = " + calculateProduct(a, b));

        sc.close();
    }

    public static int calculateProduct(int a, int b) {
        return a * b;
    }
}
