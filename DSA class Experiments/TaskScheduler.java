import java.util.*;

// Task Class
class Task {
    int id;
    int priority;
    int executionTime;

    Task(int id, int priority, int executionTime) {
        this.id = id;
        this.priority = priority;
        this.executionTime = executionTime;
    }
}

// Comparator for Max Heap (Higher priority first)
class TaskComparator implements Comparator<Task> {
    public int compare(Task t1, Task t2) {
        return t2.priority - t1.priority;
    }
}

// Main Scheduler Class
class TaskScheduler {
    private PriorityQueue<Task> pq;

    public TaskScheduler() {
        pq = new PriorityQueue<>(new TaskComparator());
    }

    // Add Task
    public void addTask(int id, int priority, int time) {
        pq.add(new Task(id, priority, time));
        System.out.println("✅ Task Added Successfully!");
    }

    // Execute Task
    public void executeTask() {
        if (pq.isEmpty()) {
            System.out.println("❌ No tasks to execute!");
            return;
        }

        Task t = pq.poll();

        System.out.println("\n🚀 Executing Task:");
        System.out.println("Task ID: " + t.id);
        System.out.println("Priority: " + t.priority);
        System.out.println("Execution Time: " + t.executionTime + " units");
    }

    // Display Tasks
    public void displayTasks() {
        if (pq.isEmpty()) {
            System.out.println("⚠️ No tasks available!");
            return;
        }

        PriorityQueue<Task> temp = new PriorityQueue<>(pq);

        System.out.println("\n📋 Pending Tasks (High → Low Priority):");
        while (!temp.isEmpty()) {
            Task t = temp.poll();
            System.out.println("Task ID: " + t.id +
                               " | Priority: " + t.priority +
                               " | Time: " + t.executionTime);
        }
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskScheduler scheduler = new TaskScheduler();

        while (true) {
            System.out.println("\n====== TASK SCHEDULER MENU ======");
            System.out.println("1. Add Task");
            System.out.println("2. Execute Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Task ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Priority: ");
                    int priority = sc.nextInt();

                    System.out.print("Enter Execution Time: ");
                    int time = sc.nextInt();

                    scheduler.addTask(id, priority, time);
                    break;

                case 2:
                    scheduler.executeTask();
                    break;

                case 3:
                    scheduler.displayTasks();
                    break;

                case 4:
                    System.out.println("👋 Exiting Program...");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}