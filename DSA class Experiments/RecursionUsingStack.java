import java.util.Stack;
public class RecursionUsingStack {
    static int factorial(int n) {
        Stack<Integer> stack = new Stack<>();

        // Simulate recursive calls
        while (n > 1) {
            stack.push(n);
            n--;
        }

        int result = 1;

        // Simulate returning phase
        while (!stack.isEmpty()) {
            result *= stack.pop();
        }

        return result;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("Factorial of " + n + " = " + factorial(n));
    }
}
