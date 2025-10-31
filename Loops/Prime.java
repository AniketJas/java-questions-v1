import java.util.*;

public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int i = 2;

        for (; i < num; i++) {
            if (num % i == 0) {
                System.out.println("Not Prime");
                break;
            }
        }

        if (i == num) {
            System.out.println("Prime Number");
        }

        sc.close();
    }
}
