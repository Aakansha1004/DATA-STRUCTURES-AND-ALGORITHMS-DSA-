class QueueArray {
    int front = 0, rear = -1, size = 0;
    int[] arr = new int[10];

    void enqueue(int x) {
        if (rear == arr.length - 1) {
            System.out.println("Queue Overflow");
            return;
        }
        arr[++rear] = x;
        size++;
        System.out.println(x + " enqueued");
    }

    int dequeue() {
        if (size == 0) {
            System.out.println("Queue Underflow");
            return -1;
        }
        int val = arr[front++];
        size--;
        return val;
    }

    void display() {
        if (size == 0) {
            System.out.println("Queue Empty");
            return;
        }
        for (int i = front; i <= rear; i++)
            System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        QueueArray q = new QueueArray();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display();
        System.out.println("Dequeued: " + q.dequeue());
        q.display();
    }
}
