import java.util.Arrays;
import java.util.Scanner;

public class TriangleClassification {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // 1. Reject invalid sides
        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.print("NotATriangle");
            return;
        }

        // 2. Sort sides to make right triangle detection order-independent
        int[] sides = {a, b, c};
        Arrays.sort(sides);
        a = sides[0];
        b = sides[1];
        c = sides[2];

        // 3. Enforce triangle inequality
        if (a + b <= c) {
            System.out.print("NotATriangle");
        }
        // 4. Equilateral
        else if (a == b && b == c) {
            System.out.print("Equilateral");
        }
        // 5. Right Triangle
        else if (a * a + b * b == c * c) {
            System.out.print("RightTriangle");
        }
        // 6. Isosceles
        else if (a == b || b == c) {
            System.out.print("Isosceles");
        }
        // 7. Scalene
        else {
            System.out.print("Scalene");
        }

        sc.close();
    }
}
