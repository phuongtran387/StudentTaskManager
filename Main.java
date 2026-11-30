import java.util.Scanner;

/**
 * Main.java
 * Shows a console menu and lets the user interact with the TaskManager.
 */
public class Main {

    // One Scanner is shared by all the helper methods below
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        boolean running = true;

        System.out.println("=== Student Task Manager ===");

        while (running) {
            printMenu();
            int choice = readInt("Choose an option (1-6): ");

            if (choice == 1) {
                addTask(manager);
            } else if (choice == 2) {
                manager.displayAllTasks();
            } else if (choice == 3) {
                manager.displayHighestPriorityTask();
            } else if (choice == 4) {
                completeTask(manager);
            } else if (choice == 5) {
                removeTask(manager);
            } else if (choice == 6) {
                System.out.println("Goodbye!");
                running = false;
            } else {
                System.out.println("Invalid choice. Please enter a number from 1 to 6.");
            }
        }
        scanner.close();
    }

    // Print the menu options
    private static void printMenu() {
        System.out.println();
        System.out.println("1. Add a task");
        System.out.println("2. Show all tasks");
        System.out.println("3. Show highest-priority task");
        System.out.println("4. Mark a task as completed");
        System.out.println("5. Remove a task");
        System.out.println("6. Exit");
    }

    // Ask the user for task details, then add the task
    private static void addTask(TaskManager manager) {
        System.out.print("Task name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Task name cannot be empty.");
            return;
        }

        String deadline = readDeadline();

        int priority = readInt("Priority (1-5, where 5 is highest): ");
        while (priority < 1 || priority > 5) {
            System.out.println("Priority must be between 1 and 5.");
            priority = readInt("Priority (1-5, where 5 is highest): ");
        }

        manager.addTask(new Task(name, deadline, priority));
        System.out.println("Task added!");
    }

    private static void completeTask(TaskManager manager) {
        System.out.print("Name of the task to mark as completed: ");
        String name = scanner.nextLine().trim();
        if (manager.markTaskCompleted(name)) {
            System.out.println("Task marked as completed.");
        } else {
            System.out.println("No task found with that name.");
        }
    }

    private static void removeTask(TaskManager manager) {
        System.out.print("Name of the task to remove: ");
        String name = scanner.nextLine().trim();
        if (manager.removeTask(name)) {
            System.out.println("Task removed.");
        } else {
            System.out.println("No task found with that name.");
        }
    }

    // Keep asking until the user types a valid whole number.
    // try/catch stops the program from crashing on bad input like "abc".
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String text = scanner.nextLine().trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("That is not a valid number. Try again.");
            }
        }
    }

    // Keep asking until the user types a date like 2026-12-05
    private static String readDeadline() {
        while (true) {
            System.out.print("Deadline (yyyy-MM-dd, e.g. 2026-12-05): ");
            String text = scanner.nextLine().trim();
            if (isValidDate(text)) {
                return text;
            }
            System.out.println("Invalid date format. Please use yyyy-MM-dd.");
        }
    }

    // Simple date check: 10 characters, digits everywhere except
    // the dashes at positions 4 and 7, month 01-12, day 01-31.
    private static boolean isValidDate(String text) {
        if (text.length() != 10 || text.charAt(4) != '-' || text.charAt(7) != '-') {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (i != 4 && i != 7 && !Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        int month = Integer.parseInt(text.substring(5, 7));
        int day = Integer.parseInt(text.substring(8, 10));
        return month >= 1 && month <= 12 && day >= 1 && day <= 31;
    }
}