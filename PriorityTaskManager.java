import java.util.*;

/*
CO1: Sorting tasks by priority
CO2: Linked List for storing tasks
CO3: Queue for processing tasks
CO4: HashMap for user login and task status
*/

class Task {
    String title;
    String description;
    String date;
    String time;
    String priority;
    String status;

    public Task(String title, String description, String date, String time, String priority) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.time = time;
        this.priority = priority;
        this.status = "Active";
    }

    public void display() {
        System.out.println("----------------------------");
        System.out.println("Task: " + title);
        System.out.println("Description: " + description);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Priority: " + priority);
        System.out.println("Status: " + status);
    }
}

/* Linked List Node */
class TaskNode {
    Task task;
    TaskNode next;

    public TaskNode(Task task) {
        this.task = task;
        this.next = null;
    }
}

/* Linked List */
class TaskLinkedList {

    TaskNode head;

    public void addTask(Task task) {

        TaskNode newNode = new TaskNode(task);

        if (head == null) {
            head = newNode;
            return;
        }

        TaskNode temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public TaskNode getHead() {
        return head;
    }

    public void displayTasks() {

        if (head == null) {
            System.out.println("No tasks available.");
            return;
        }

        TaskNode temp = head;

        while (temp != null) {
            temp.task.display();
            temp = temp.next;
        }
    }
}

public class PriorityTaskManager {

    static Scanner sc = new Scanner(System.in);

    /* User database */
    static HashMap<String, String> users = new HashMap<>();

    /* Task structures */
    static TaskLinkedList taskList = new TaskLinkedList();
    static Queue<Task> taskQueue = new LinkedList<>();

    /* Task status tracking */
    static HashMap<String, Integer> taskStatus = new HashMap<>();

    static int completedToday = 0;
    static int completedMonth = 0;

    static String currentUser = "";

    public static void main(String[] args) {

        taskStatus.put("Active", 0);
        taskStatus.put("Completed", 0);
        taskStatus.put("Overdue", 0);

        while (true) {

            System.out.println("\n===== TASK MANAGEMENT SYSTEM =====");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    register();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    /* Register */
    static void register() {

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        users.put(username, password);

        System.out.println("Registration successful!");
    }

    /* Login */
    static void login() {

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (users.containsKey(username) && users.get(username).equals(password)) {

            currentUser = username;
            System.out.println("Login successful!");

            dashboard();

        } else {

            System.out.println("Invalid login credentials.");
        }
    }

    /* Dashboard */
    static void dashboard() {

        while (true) {

            System.out.println("\n===== DASHBOARD =====");
            System.out.println("1 Add Task");
            System.out.println("2 View All Tasks");
            System.out.println("3 Mark Task Completed");
            System.out.println("4 View Task Status");
            System.out.println("5 View Progress Tracking");
            System.out.println("6 Sort Tasks by Priority");
            System.out.println("7 Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addTask();
                    break;

                case 2:
                    taskList.displayTasks();
                    break;

                case 3:
                    markCompleted();
                    break;

                case 4:
                    viewStatus();
                    break;

                case 5:
                    viewProgress();
                    break;

                case 6:
                    sortTasksByPriority();
                    break;

                case 7:
                    System.out.println("Logged out.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    /* Add Task */
    static void addTask() {

        System.out.print("Enter task title: ");
        String title = sc.nextLine();

        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        System.out.print("Enter date: ");
        String date = sc.nextLine();

        System.out.print("Enter time: ");
        String time = sc.nextLine();

        System.out.print("Enter priority (High/Medium/Low): ");
        String priority = sc.nextLine();

        Task task = new Task(title, desc, date, time, priority);

        taskQueue.add(task);

        processQueue();

        System.out.println("Task added successfully!");
    }

    /* Process Queue */
    static void processQueue() {

        while (!taskQueue.isEmpty()) {

            Task t = taskQueue.poll();

            taskList.addTask(t);

            taskStatus.put("Active", taskStatus.get("Active") + 1);
        }
    }

    /* Mark Completed */
    static void markCompleted() {

        System.out.print("Enter task title: ");
        String title = sc.nextLine();

        TaskNode temp = taskList.getHead();

        while (temp != null) {

            if (temp.task.title.equalsIgnoreCase(title)) {

                temp.task.status = "Completed";

                taskStatus.put("Active", taskStatus.get("Active") - 1);
                taskStatus.put("Completed", taskStatus.get("Completed") + 1);

                completedToday++;
                completedMonth++;

                System.out.println("Task marked as completed!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Task not found.");
    }

    /* View Status */
    static void viewStatus() {

        System.out.println("\n===== TASK STATUS =====");

        System.out.println("Active Tasks: " + taskStatus.get("Active"));
        System.out.println("Completed Tasks: " + taskStatus.get("Completed"));
        System.out.println("Overdue Tasks: " + taskStatus.get("Overdue"));
    }

    /* Progress Tracking */
    static void viewProgress() {

        System.out.println("\n===== PROGRESS REPORT =====");

        System.out.println("Completed Today: " + completedToday);
        System.out.println("Completed This Month: " + completedMonth);
    }

    /* Priority Sorting (CO1) */
    static void sortTasksByPriority() {

        List<Task> list = new ArrayList<>();

        TaskNode temp = taskList.getHead();

        while (temp != null) {
            list.add(temp.task);
            temp = temp.next;
        }

        list.sort((a, b) -> priorityValue(a.priority) - priorityValue(b.priority));

        System.out.println("\n===== SORTED TASKS =====");

        for (Task t : list) {
            t.display();
        }
    }

    static int priorityValue(String p) {

        if (p.equalsIgnoreCase("High"))
            return 1;
        else if (p.equalsIgnoreCase("Medium"))
            return 2;
        else
            return 3;
    }
}