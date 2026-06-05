import java.util.Stack;
public class InfixToPrefix {
    static int precedence(char c) {
        switch (c) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 3;
        }
        return -1;
    }

    static String reverse(String s) {
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString();
    }

    static String infixToPostfix(String exp) {
        Stack<Character> st = new Stack<>();
        String result = "";

        for (char c : exp.toCharArray()) {

            if (Character.isLetterOrDigit(c)) result += c;
            else if (c == '(') st.push(c);
            else if (c == ')') {
                while (!st.isEmpty() && st.peek() != '(')
                    result += st.pop();
                st.pop();
            }
            else {
                while (!st.isEmpty() && precedence(c) <= precedence(st.peek()))
                    result += st.pop();
                st.push(c);
            }
        }

        while (!st.isEmpty()) result += st.pop();
        return result;
    }

    static String infixToPrefix(String exp) {
        String rev = reverse(exp);

        // replace brackets after reversing
        rev = rev.replace('(', '#');
        rev = rev.replace(')', '(');
        rev = rev.replace('#', ')');

        String postfix = infixToPostfix(rev);
        return reverse(postfix);
    }

    public static void main(String[] args) {
        String exp = "(A+B)*C-D";
        System.out.println("Prefix: " + infixToPrefix(exp));
    }
}
