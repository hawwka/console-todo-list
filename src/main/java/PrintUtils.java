import java.util.List;

public final class PrintUtils {
    
    private PrintUtils() {
        throw new UnsupportedOperationException();
    }

    public static void printAllTasks(List<Task> tasks) {
        for (int i = 0; i < tasks.size(); i++) {
            var task = tasks.get(i);    
            var checkbox = task.getStatus() ? "[x]" : "[ ]";
            System.out.println((i + 1) + ". " + checkbox + " " + task.getName());
        }
    }

    public static void printMenu() {
        System.out.println("""
        >>> Меню
        1. Создать задачу
        2. Показать все задачи
        3. Удалить задачу
        4. Отметить задачу как выполненную
        0. Завершить работу приложения

        Выберите пункт меню:
        """);
    }
}
