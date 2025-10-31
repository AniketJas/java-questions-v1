
/*

*      *
**    **
***  ***
********
********
***  ***
**    **
*      *

*/
import java.util.*;

public class Butterfly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // int n = 4;

        // 1st part
        for (int i = 1; i <= n; i++) {
            // 1st->star
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // 2nd -> spaces
            for (int j = 1; j <= (n - i) * 2; j++) {
                System.out.print(" ");
            }
            // 3rd -> star
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 2nd half
        for (int i = n; i >= 1; i--) {
            // 1st->star
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // 2nd->spaces
            for (int j = 1; j <= (n - i) * 2; j++) {
                System.out.print(" ");
            }
            // 3rd->star
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
