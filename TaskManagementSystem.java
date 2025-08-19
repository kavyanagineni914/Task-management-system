// Abstract Class
abstract class AbstractTaskList {
    public abstract void addTask(String name, int priority);
    public abstract void showTasks();
}

// Node class
class TaskNode {
    String taskName;
    int priority;
    TaskNode next;
    TaskNode prev;

    public TaskNode(String taskName, int priority) {
        this.taskName = taskName;
        this.priority = priority;
        this.next = null;
        this.prev = null;
    }
}

// Concrete Doubly Linked List
class DoublyLinkedList extends AbstractTaskList {
    private TaskNode head;

    @Override
    public void addTask(String name, int priority) {
        TaskNode newTask = new TaskNode(name, priority);
        if (head == null) {
            head = newTask;
        } else {
            TaskNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newTask;
            newTask.prev = temp; // set previous pointer
        }
    }

    @Override
    public void showTasks() {
        TaskNode temp = head;
        System.out.print("Task List: ");
        while (temp != null) {
            System.out.print("[Task: \"" + temp.taskName + "\", Priority: " + temp.priority + "] <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

// Main class
public class TaskManagementSystem {
    public static void main(String[] args) {
        AbstractTaskList taskList = new DoublyLinkedList();
        taskList.addTask("Design Database", 1);
        taskList.addTask("Develop Login Module", 2);
        taskList.addTask("Test Application", 3);

        // Displaying tasks
        taskList.showTasks();
    }
}
