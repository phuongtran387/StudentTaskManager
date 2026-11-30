/**
 * Task.java
 * Represents ONE task that a student needs to do.
 *
 * This class implements Comparable<Task>. That means Java knows how to
 * compare two Task objects, which is what the PriorityQueue needs in order
 * to decide which task comes first.
 */
public class Task implements Comparable<Task> {

    // ----- Fields (the data every task stores) -----
    // They are private so other classes must use getters/setters (encapsulation).
    private String name;
    private String deadline;      // written as yyyy-MM-dd, for example 2026-12-05
    private int priority;         // 1 (lowest) to 5 (highest)
    private boolean completed;    // true = done, false = not done yet

    // ----- Constructors -----

    // Constructor 1: a brand-new task is always "not completed"
    public Task(String name, String deadline, int priority) {
        this.name = name;
        this.deadline = deadline;
        this.priority = priority;
        this.completed = false;
    }

    // Constructor 2: lets us choose the completion status ourselves
    public Task(String name, String deadline, int priority, boolean completed) {
        this.name = name;
        this.deadline = deadline;
        this.priority = priority;
        this.completed = completed;
    }

    // ----- Getters (read the data) -----

    public String getName() {
        return name;
    }

    public String getDeadline() {
        return deadline;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    // ----- Setters (change the data) -----

    public void setName(String name) {
        this.name = name;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    // WARNING: do not call this on a task that is currently inside the
    // PriorityQueue. The queue would not re-sort itself. (To change a
    // priority safely: remove the task, change it, then add it again.)
    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    // ----- Ordering rule used by the PriorityQueue -----
    // A NEGATIVE number means "this task comes BEFORE the other task".
    @Override
    public int compareTo(Task other) {
        // Rule 1: higher priority number comes first (5 before 1)
        if (this.priority != other.priority) {
            return other.priority - this.priority;
        }
        // Rule 2: if priorities are equal, the earlier deadline comes first.
        // Dates written as yyyy-MM-dd can be compared like normal text.
        return this.deadline.compareTo(other.deadline);
    }

    // ----- How a task looks when we print it -----
    @Override
    public String toString() {
        String status;
        if (completed) {
            status = "Done";
        } else {
            status = "Not done";
        }
        return "[Priority " + priority + "] " + name
                + " | Deadline: " + deadline
                + " | Status: " + status;
    }
}