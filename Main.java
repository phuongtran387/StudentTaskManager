import java.util.ArrayList;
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
            // readIntInRange keeps asking until the user types a number from 1 to 6,
            // so choice is always valid here.
            int choice = readIntInRange("Choose an option (1-6): ", 1, 6);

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
            } else {
                // choice must be 6 (the only option left)
                System.out.println("Goodbye!");
                running = false;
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
        String name = readLine();
        if (name.isEmpty()) {
            System.out.println("Task name cannot be empty.");
            return;
        }

        String deadline = readDeadline();

        // Letters, blanks, and numbers outside 1-5 are all rejected and asked again
        int priority = readIntInRange("Priority (1-5, where 5 is highest): ", 1, 5);

        manager.addTask(new Task(name, deadline, priority));
        System.out.println("Task added!");
    }

    // Show a numbered list of tasks and let the user pick one by number.
    // Returns the chosen Task, or null if there are no tasks or the user
    // types 0 to cancel.
    private static Task chooseTask(TaskManager manager, String message) {
        ArrayList<Task> sorted = manager.getSortedTasks();
        if (sorted.isEmpty()) {
            System.out.println("There are no tasks yet.");
            return null;
        }

        manager.displayAllTasks();
        int number = readIntInRange(message + " (0 to cancel): ", 0, sorted.size());
        if (number == 0) {
            System.out.println("Cancelled.");
            return null;
        }
        // The list on screen starts at 1, but ArrayList positions start at 0
        return sorted.get(number - 1);
    }

    private static void completeTask(TaskManager manager) {
        Task task = chooseTask(manager, "Number of the task to mark as completed");
        if (task != null) {
            manager.markTaskCompleted(task);
            System.out.println("Task marked as completed.");
        }
    }

    private static void removeTask(TaskManager manager) {
        Task task = chooseTask(manager, "Number of the task to remove");
        if (task != null) {
            manager.removeTask(task);
            System.out.println("Task removed.");
        }
    }

    // Read one line of text from the user.
    // If the input has ended (for example the user pressed Ctrl+D), there is
    // no next line, so we exit politely instead of crashing.
    private static String readLine() {
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("Input ended. Goodbye!");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    // Keep asking until the user types a whole number from min to max.
    // try/catch stops the program from crashing on bad input like "abc".
    private static int readIntInRange(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String text = readLine();
            try {
                int number = Integer.parseInt(text);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                // Letters, blank input, decimals, or a number too big for int
                System.out.println("That is not a valid number. Please enter a number from "
                        + min + " to " + max + ".");
            }
        }
    }

    // Keep asking until the user types a date like 2026-12-05
    private static String readDeadline() {
        while (true) {
            System.out.print("Deadline (yyyy-MM-dd, e.g. 2026-12-05): ");
            String text = readLine();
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