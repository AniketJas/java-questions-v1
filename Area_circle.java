import java.util.*;

public class Area_circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Radius = ");
        int radius = sc.nextInt();

        final float PI = 3.14f;
        float area = PI * radius * radius;

        System.out.println("Area of circle = " + area);

        sc.close();
    }
}
