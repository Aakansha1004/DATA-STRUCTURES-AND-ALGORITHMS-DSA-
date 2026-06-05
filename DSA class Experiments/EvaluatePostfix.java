import java.util.Stack;

public class EvaluatePostfix {

    static int evaluate(String exp) {
        Stack<Integer> st = new Stack<>();

        for (char c : exp.toCharArray()) {

            if (Character.isDigit(c)) {
                st.push(c - '0');   // convert char to int
            }
            else {
                int b = st.pop();
                int a = st.pop();

                switch (c) {
                    case '+': st.push(a + b); break;
                    case '-': st.push(a - b); break;
                    case '*': st.push(a * b); break;
                    case '/': st.push(a / b); break;
                }
            }
        }

        return st.pop();
    }

    public static void main(String[] args) {
        String exp = "231*+9-";  // Example
        System.out.println("Result = " + evaluate(exp));
    }
}
