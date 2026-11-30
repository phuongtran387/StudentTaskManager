import java.util.PriorityQueue;

/**
 * TaskManager.java
 * Stores all tasks in a PriorityQueue and provides the actions
 * the user can do (add, show, complete, remove).
 *
 * A PriorityQueue always keeps the "best" item at the front.
 * Here, "best" is decided by Task.compareTo(): highest priority first,
 * then earliest deadline.
 */
public class TaskManager {

    // The PriorityQueue that holds every task
    private PriorityQueue<Task> tasks;

    // Constructor: start with an empty queue
    public TaskManager() {
        tasks = new PriorityQueue<Task>();
    }

    // Add a new task to the queue
    public void addTask(Task task) {
        tasks.add(task);
    }

    // Show ALL tasks, ordered from most important to least important.
    // If we called poll() on the real queue, the tasks would be deleted.
    // So we make a COPY of the queue and poll from the copy instead.
    public void displayAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("There are no tasks yet.");
            return;
        }

        PriorityQueue<Task> copy = new PriorityQueue<Task>(tasks);
        int number = 1;
        while (!copy.isEmpty()) {
            Task t = copy.poll();   // poll() removes and returns the front task
            System.out.println(number + ". " + t);
            number++;
        }
    }

    // Show the highest-priority task that is NOT completed yet.
    public void displayHighestPriorityTask() {
        PriorityQueue<Task> copy = new PriorityQueue<Task>(tasks);

        while (!copy.isEmpty()) {
            Task t = copy.poll();
            if (!t.isCompleted()) {
                System.out.println("Your most important task is:");
                System.out.println(t);
                return;
            }
        }
        System.out.println("No pending tasks. You are all caught up!");
    }

    // Look for a task by name (ignores upper/lower case).
    // Returns the Task, or null if it was not found.
    private Task findTaskByName(String name) {
        for (Task t : tasks) {
            if (t.getName().equalsIgnoreCase(name)) {
                return t;
            }
        }
        return null;
    }

    // Mark a task as completed. Returns true if it worked.
    // Changing "completed" does not affect the ordering,
    // so the queue stays correct.
    public boolean markTaskCompleted(String name) {
        Task t = findTaskByName(name);
        if (t == null) {
            return false;
        }
        t.setCompleted(true);
        return true;
    }

    // Remove a task from the queue. Returns true if it worked.
    public boolean removeTask(String name) {
        Task t = findTaskByName(name);
        if (t == null) {
            return false;
        }
        tasks.remove(t);
        return true;
    }

    // Is the queue empty? (handy for Main)
    public boolean isEmpty() {
        return tasks.isEmpty();
    }
}