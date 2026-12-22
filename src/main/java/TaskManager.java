import java.util.Scanner;

public class TaskManager {
    private final TaskHandler taskHandler = new TaskHandler();

    private boolean isRunning = false;

    public void start() {
        var scanner = new Scanner(System.in);

        isRunning = true;

        while (isRunning) {
            Utils.printMenu();
            var answer = readInt(scanner);
            executeCommand(answer, scanner);
        }
        scanner.close();
    }

    private void executeCommand(int command, Scanner scanner) {
        switch (command) {
            case 1:
                createTask(scanner);
                break;
            case 2:
                if (hasTasks())
                    Utils.printAllTasks(taskHandler.getTasks());
                break;
            case 3:
                if (hasTasks())
                    deleteTask(scanner);
                break;
            case 4:
                if (hasTasks())
                    completeTask(scanner);
                break;
            case 0:
                isRunning = false;
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + command);
        }
    }

    private boolean hasTasks() {
        if (taskHandler.getTasks().isEmpty()) {
            System.out.println("Список задач пуст.");
            return false;
        }
        return true;
    }

    private void deleteTask(Scanner scanner) {
        System.out.println("Введите номер задачи которую хотите удалить: ");
        int answer = readValidTaskNumber(scanner);
        var task = taskHandler.getTasks().get(answer - 1);
        var id = task.getId();
        taskHandler.removeTaskById(id);
        System.out.println("Удалена задача: " + task.getName() + " id=" + task.getId());
    }

    private void completeTask(Scanner scanner) {
        System.out.println("Введите номер задачи которую хотите завершить: ");
        int answer = readValidTaskNumber(scanner);
        var task = taskHandler.getTaskByIndex(answer - 1);
        taskHandler.completeTask(task.getId());
        System.out.println("Задача: " + task.getName() + " завершена!");
    }

    private int readValidTaskNumber(Scanner scanner) {
        var tasks = taskHandler.getTasks();

        while (true) {
            Utils.printAllTasks(tasks);
            var answer = readInt(scanner);
            if (answer >= 1 && answer <= tasks.size())
                return answer;
            System.out.println("Выбран некорректный номер задачи!");
        }
    }

    private void createTask(Scanner scanner) {
        String answer;
        do {
            System.out.println("Введите название задачи: ");

            answer = scanner.nextLine().strip();
            if (answer.isBlank()) {
                System.out.println("Название не может быть пустым!");
            }

        } while (answer.isBlank());

        if (taskHandler.addTask(new Task(answer))) {
            System.out.println("Задача: " + answer + " создана успешно!");
        }
    }

    private int readInt(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().strip();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число!");
            }
        }
    }
}
