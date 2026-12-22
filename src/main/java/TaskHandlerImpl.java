import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TaskHandlerImpl implements TaskHandler {
    private final List<Task> tasks = new ArrayList<>();

    @Override
    public List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    @Override
    public boolean addTask(Task task) {
        if (task == null) {
            return false;
        }
        return tasks.add(task);
    }

    @Override
    public boolean removeTaskById(long id) {
        return tasks.removeIf(t -> t.getId() == id);
    }

    @Override
    public boolean completeTask(long id) {
        return findTaskById(id)
                .map(task -> {
                    task.setStatus(true);
                    return true;
                })
                .orElse(false);
    }

    @Override
    public Task getTaskByIndex(int index) {
        return tasks.get(index);
    }

    @Override
    public List<Task> getTasksByPriority(int priorityFrom, int priorityTo) {
        return tasks.stream()
                .filter(task -> task.getPriority() >= priorityFrom && task.getPriority() <= priorityTo)
                .sorted(Comparator.comparingInt(Task::getPriority))
                .toList();
    }

    @Override
    public List<Task> getTasksDueToday() {
        var today = LocalDate.now();
        return tasks.stream()
                .filter(task -> today.equals(task.getDeadline()))
                .toList();
    }

    @Override
    public List<Task> getOverdueTasks() {
        var today = LocalDate.now();
        return tasks.stream()
                .filter(task -> task.getDeadline() != null)
                .filter(task -> !task.getStatus())
                .filter(task -> today.isAfter(task.getDeadline()))
                .toList();
    }

    private Optional<Task> findTaskById(long id) {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
    }
}
