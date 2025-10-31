import java.util.Scanner;

public class PerimeterCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float radius = sc.nextFloat();

        double perimeter = circumference(radius);
        System.out.println("Circumference = " + perimeter);
        sc.close();
    }

    public static double circumference(float radius) {
        return (2 * 3.14 * radius);
    }
}
