import java.util.*;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number : ");
        int num1 = sc.nextInt();

        System.out.print("Enter the second number less than first number : ");
        int num2 = sc.nextInt();

        System.out.println("Sum of " + num1 + " & " + num2 + " = " + (num1 + num2));
        System.out.println("Differnce of " + num1 + " & " + num2 + " = " + (num1 - num2));
        System.out.println("Product of " + num1 + " & " + num2 + " = " + (num1 * num2));
        System.out.println("Quotient of " + num1 + " & " + num2 + " = " + (num1 / num2));
        System.out.println("Remainder of " + num1 + " & " + num2 + " = " + (num1 % num2));

        sc.close();
    }
}
