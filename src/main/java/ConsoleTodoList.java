import java.util.Scanner;


public class ConsoleTodoList {
    private final int MAX_TASKS = 5;
    private Task[] tasks = new Task[MAX_TASKS];
    private int size = 0;
    private boolean running = false;

    public void Run() {
        running = true;
        while (running) {
            ShowMainMenu();
            ProcessUserInput();
        }
    }

    private int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Введите целое число!");
            scanner.nextLine();    
        }
        scanner.close();
        return scanner.nextInt(); 
    }

    private void ProcessUserInput() {
        Scanner scanner = new Scanner(System.in);

        var answer = readInt(scanner);
        
        switch (answer) {
            case 0:
                ExitApplication();
                break;
            case 1:
                CreateTask();
                break;
            case 2:
                ShowTasks();
                break;
            case 3:
                ShowRemovingTaskMenu();
                break;
            case 4:
                CompleteTask();
            default:
                break;
        }
    }
    
    private void ShowMainMenu() {
        System.out.println(">>> Меню:");
        System.out.println("1. Создать задачу");
        System.out.println("2. Показать все задачи");
        System.out.println("3. Удалить задачу");
        System.out.println("4. Отметить задачу как выполненную");
        System.out.println("0. Завершить работу приложения");
        System.err.println();
        System.out.println("Выеберите пункт меню:");
    }
    
    private void CreateTask() {
        if (size >= MAX_TASKS) {
            System.out.println("Достигнут лимит задач. Удалите одну задачу перед тем как добавлять новую.");
            return;
        }
        System.out.println("Введите описание задачи:");
        
        var scanner = new Scanner(System.in);
        String answer = scanner.nextLine();    
        System.out.println("Задача добавлена!");

        tasks[size] = new Task(answer);
        size++;
    }

    private boolean ShowTasks() {        
        if (size == 0) {
            System.out.println("Список задач пока что пуст.");
            System.out.println();
            return false;
        } 
        for (int i = 0; i < size; i++) {
            var checkbox = tasks[i].isComplete() ? "[x]" : "[ ]";
            var name = tasks[i].getName();
            System.out.println((i + 1) + ". " + checkbox + name);
        }
        System.out.println();
        return true;
    }

    private void ShowRemovingTaskMenu() {
        if (!ShowTasks())
            return;
        
        System.out.println("Введите номер задачи которую собираетесь удалить: ");
        int answer = readInt(new Scanner(System.in));
        RemoveTask(answer - 1);
        System.out.println("Задача удалена!");
    }

    private void RemoveTask(int taskIndex)  {
        size--;
        for (int i = taskIndex; i < size; i++) {
            tasks[i] = tasks[i + 1];
        }
        tasks[size] = null;
    }
    
    private void CompleteTask() {
        ShowTasks();
        System.out.println("Введите номер выполненной задачи:");
        int answer = readInt(new Scanner(System.in));
        tasks[answer - 1].MarkComplete();
    }
    
    private void ExitApplication() {
        running = false;
    }
}


