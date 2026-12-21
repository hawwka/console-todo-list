import java.util.Scanner;


public class ConsoleTodoList {
    private final int MAX_TASKS = 5;
    private Task[] tasks = new Task[MAX_TASKS];
    private int size = 0;
    private boolean running = false;

    public void run() {
        var scanner = new Scanner(System.in);
        running = true;
        while (running) {
            showMainMenu();
            processUserInput(scanner);
        }
        scanner.close();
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

    private void processUserInput(Scanner scanner) {        
        var answer = readInt(scanner);
        
        switch (answer) {
            case 0:
                exitApplication();
                break;
            case 1:
                createTask(scanner);
                break;
            case 2:
                showTasks();
                break;
            case 3:
                showRemovingTaskMenu(scanner);
                break;
            case 4:
                completeTask(scanner);
            default:
                break;
        }
    }
    
    private void showMainMenu() {
        System.out.println(">>> Меню:");
        System.out.println("1. Создать задачу");
        System.out.println("2. Показать все задачи");
        System.out.println("3. Удалить задачу");
        System.out.println("4. Отметить задачу как выполненную");
        System.out.println("0. Завершить работу приложения");
        System.err.println();
        System.out.println("Выеберите пункт меню:");
    }
    
    private void createTask(Scanner scanner) {
        if (size >= MAX_TASKS) {
            System.out.println("Достигнут лимит задач. Удалите одну задачу перед тем как добавлять новую.");
            return;
        }
        String answer = "";
        do {
            System.out.println("Введите описание задачи:");
            answer = scanner.nextLine().strip();
            if (answer.isBlank()) {
                System.out.println("Название не может быть пустым!");
            }

        } while (answer.isBlank());
        
        System.out.println("Задача добавлена!");

        tasks[size] = new Task(answer);
        size++;
    }

    private boolean showTasks() {    
        System.out.println();
        if (size == 0) {
            System.out.println("Список задач пока что пуст.");
            System.out.println();
            return false;
        } 
        for (int i = 0; i < size; i++) {
            var checkbox = tasks[i].getStatus() ? "[x]" : "[ ]";
            var name = tasks[i].getName();
            System.out.println((i + 1) + ". " + checkbox + " " + name);
        }
        System.out.println();
        return true;
    }

    private void showRemovingTaskMenu(Scanner scanner) {
        if (!showTasks())
            return;
        
        System.out.println("Введите номер задачи которую собираетесь удалить: ");
        int answer = readInt(scanner);
        if (removeTask(answer - 1))
            System.out.println("Задача удалена!");
        else 
            System.out.println("Передан некорректный номер задачи!");
    }

    private boolean removeTask(int taskIndex)  {
        if (taskIndex < 0 || taskIndex >= size) {
            return false;
        }
        for (int i = taskIndex; i < size - 1; i++) {
            tasks[i] = tasks[i + 1];
        }
        size--;
        tasks[size] = null;
        return true;
    }
    
    private boolean completeTask(Scanner scanner) {
        if (!showTasks())
            return false;
        System.out.println("Введите номер выполненной задачи:");
        int answer = readInt(scanner);

        var index = answer - 1;
        if (index < 0 || index >= size) {
            System.out.println("Указан некорректный номер задачи!");
            return false;
        }
        tasks[answer - 1].setStatus(true);
        return true;
    }
    
    private void exitApplication() {
        running = false;
    }
}


