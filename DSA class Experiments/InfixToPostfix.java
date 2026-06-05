import java.util.Stack;

public class InfixToPostfix {

    static int precedence(char ch) {
        switch (ch) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 3;
        }
        return -1;
    }

    static String convert(String exp) {
        Stack<Character> st = new Stack<>();
        String result = "";

        for (char c : exp.toCharArray()) {

            if (Character.isLetterOrDigit(c)) {   // operand
                result += c;
            }
            else if (c == '(') {
                st.push(c);
            }
            else if (c == ')') {
                while (!st.isEmpty() && st.peek() != '(')
                    result += st.pop();
                st.pop();  // pop '('
            }
            else {  // operator
                while (!st.isEmpty() && precedence(c) <= precedence(st.peek()))
                    result += st.pop();
                st.push(c);
            }
        }

        while (!st.isEmpty())
            result += st.pop();

        return result;
    }

    public static void main(String[] args) {
        String exp = "(A+B)*C-D";
        System.out.println("Postfix: " + convert(exp));
    }
}
