import java.util.ArrayList;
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

    // Return all tasks in a list, ordered from most important to least important.
    // If we called poll() on the real queue, the tasks would be deleted.
    // So we make a COPY of the queue and poll from the copy instead.
    // The real queue is not changed. Position 0 of the list is the front task.
    public ArrayList<Task> getSortedTasks() {
        ArrayList<Task> sorted = new ArrayList<Task>();
        PriorityQueue<Task> copy = new PriorityQueue<Task>(tasks);
        while (!copy.isEmpty()) {
            sorted.add(copy.poll());   // poll() removes and returns the front task
        }
        return sorted;
    }

    // Show ALL tasks as a numbered list, most important first.
    // Main uses the same list (getSortedTasks) when the user picks a task by
    // number, so the numbers always match what the user sees.
    public void displayAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("There are no tasks yet.");
            return;
        }

        ArrayList<Task> sorted = getSortedTasks();
        for (int i = 0; i < sorted.size(); i++) {
            System.out.println((i + 1) + ". " + sorted.get(i));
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

    // Mark one specific task as completed.
    // We receive the exact Task object the user picked, so two tasks with the
    // same name can never be mixed up.
    // Changing "completed" does not affect the ordering,
    // so the queue stays correct.
    public void markTaskCompleted(Task task) {
        task.setCompleted(true);
    }

    // Remove one specific task from the queue. Returns true if it worked.
    // PriorityQueue.remove() looks for that exact object (Task does not
    // define its own equals method), so only the picked task is removed,
    // even if other tasks have the same name.
    public boolean removeTask(Task task) {
        return tasks.remove(task);
    }

    // Is the queue empty? (handy for Main)
    public boolean isEmpty() {
        return tasks.isEmpty();
    }
}