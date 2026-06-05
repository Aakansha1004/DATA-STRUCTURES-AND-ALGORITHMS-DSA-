class DequeOperations {

    int front, rear, size;
    int arr[];

    DequeOperations(int n, int[] elements) {
        size = n;
        arr = new int[n];

        // Load the queue (already given)
        front = 0;
        rear = elements.length - 1;

        for (int i = 0; i < elements.length; i++) {
            arr[i] = elements[i];
        }
    }

    // Delete from FRONT
    int deleteFront() {
        if (front > rear) {
            System.out.println("Underflow");
            return -1;
        }
        return arr[front++];
    }

    // Delete from REAR
    int deleteRear() {
        if (front > rear) {
            System.out.println("Underflow");
            return -1;
        }
        return arr[rear--];
    }

    // Display
    void display() {
        if (front > rear) {
            System.out.println("Queue empty");
            return;
        }
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] initialQueue = {10, 20, 30, 40, 50};
        DequeOperations dq = new DequeOperations(10, initialQueue);

        dq.display();

        System.out.println("Delete from FRONT: " + dq.deleteFront());
        dq.display();

        System.out.println("Delete from REAR: " + dq.deleteRear());
        dq.display();
    }
}
