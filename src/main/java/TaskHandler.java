import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TaskHandler {
    public List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    private final List<Task> tasks = new ArrayList<>();

    public boolean addTask(Task task) {
        if (task == null)
            return false;
        return tasks.add(task);
    }

    public boolean removeTaskById(long id) {
        return tasks.removeIf(t -> t.getId() == id);
    }

    public boolean completeTask(long id) {
        Optional<Task> task = findTaskBuId(id);
        
        if (task.isPresent()) {
            task.get().setStatus(true);
            return true;
        }
        return false;
    }

    public Task getTaskByIndex(int index) {
        return tasks.get(index);
    }

    public List<Task> getTasksByPriority(int priorityFrom, int priorityTo) {
        return tasks.stream()
        .filter(task -> task.getPriority() >= priorityFrom && task.getPriority() <= priorityTo)
        .sorted(Comparator.comparingInt(Task::getPriority))
        .toList();
    }

    public List<Task> getTasksDueToday() {
        var today = LocalDate.now();
        return tasks.stream()
        .filter(task -> today.equals(task.getDeadline()))
        .toList();
    }

    public List<Task> getOverdueTasks() {
        var today = LocalDate.now();

        return tasks.stream()
        .filter(task -> task.getDeadline() != null)
        .filter(task -> !task.getStatus())
        .filter(task -> today.isAfter(task.getDeadline()))
        .toList();
    }

    private Optional<Task> findTaskBuId(long id) {
        return tasks.stream()
        .filter(t -> t.getId() == id)
        .findFirst();
    }
}
