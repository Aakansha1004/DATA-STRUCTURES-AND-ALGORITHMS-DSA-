// Implement stack using array 
class Stack {
    private int maxSize;
    private int top;
    private int[] arr;

    // Constructor
    Stack(int size) {
        maxSize = size;
        arr = new int[maxSize];
        top = -1;
    }

    // Push operation
    public void push(int x) {
        if (top == maxSize - 1) {
            System.out.println("Stack Overflow! Cannot push " + x);
            return;
        }
        arr[++top] = x;
        System.out.println(x + " pushed into stack.");
    }

    // Pop operation
    public void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow! Exiting program...");
            System.exit(0); // Exit if stack is empty
        }
        System.out.println(arr[top--] + " popped from stack.");
    }

    // Peek operation
    public void peek() {
        if (top == -1) {
            System.out.println("Stack is Empty! Exiting program...");
            System.exit(0); // Exit if stack is empty
        }
        System.out.println("Top element is: " + arr[top]);
    }
}

public class SimpleStack {
    public static void main(String[] args) {
        Stack s = new Stack(3); // stack size = 3

        // Call operations directly
        s.push(10);
        s.push(20);
        s.push(30);

        s.peek();   // Should print 30
        s.pop();    // Removes 30
        s.peek();   // Should print 20

        s.pop();    // Removes 20
        s.pop();    // Removes 10

        s.peek();   // Stack empty → program exits here
    }
}
