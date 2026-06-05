class PriorityQueueArray {
    int[] arr = new int[20];
    int size = 0;

    void enqueue(int x) {
        if (size == 20) {
            System.out.println("Queue Full");
            return;
        }
        arr[size++] = x;
        System.out.println(x + " inserted");
    }

    int dequeue() {
        if (size == 0) {
            System.out.println("Queue Empty");
            return -1;
        }

        int maxIndex = 0;
        for (int i = 1; i < size; i++) {
            if (arr[i] > arr[maxIndex])
                maxIndex = i;
        }

        int val = arr[maxIndex];

        // Shift elements left
        for (int i = maxIndex; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;

        return val;
    }

    void display() {
        for (int i = 0; i < size; i++)
            System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        PriorityQueueArray pq = new PriorityQueueArray();
        pq.enqueue(30);
        pq.enqueue(10);
        pq.enqueue(50);
        pq.enqueue(20);
        pq.display();

        System.out.println("Removed highest priority: " + pq.dequeue());
        pq.display();
    }
}
