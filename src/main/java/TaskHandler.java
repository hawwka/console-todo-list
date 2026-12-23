import java.util.List;

public interface TaskHandler {
    List<Task> getTasks();

    boolean addTask(Task task);

    boolean removeTaskById(long id);

    boolean completeTask(long id);

    Task getTaskByIndex(int index);

    List<Task> getTasksByPriority(int priorityFrom, int priorityTo);

    List<Task> getTasksDueToday();

    List<Task> getOverdueTasks();
}
