import java.util.Stack;

public class BalancedParentheses {

    // Function to check balanced parentheses
    public static boolean isBalanced(String expr) {
        // Stack to hold opening brackets
        Stack<Character> stack = new Stack<>();

        // Traverse the expression
        for (char ch : expr.toCharArray()) {
            // If opening bracket, push it
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            // If closing bracket, check for matching
            else if (ch == ')' || ch == '}' || ch == ']') {
                // If stack is empty -> no opening bracket
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop(); // get last opening

                // Check matching pair
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        // After full traversal, stack should be empty
        return stack.isEmpty();
    }

    // Main function to test
    public static void main(String[] args) {
        String expr1 = "((a+b)*[c-d])";
        String expr2 = "((())";
        String expr3 = "[{)]}";

        System.out.println(expr1 + " -> " + isBalanced(expr1));
        System.out.println(expr2 + " -> " + isBalanced(expr2));
        System.out.println(expr3 + " -> " + isBalanced(expr3));
    }
}
