import java.util.*;

public class Voting {
    static String checkEligible(int age) {
        if (age >= 18) {
            return "Eligible";
        }
        return "Not Eligible";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        System.out.println(checkEligible(age));
        sc.close();
    }
}
