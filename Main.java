import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        LocalDate today = LocalDate.now();

        Task task = new Task("Купить тетрадь", "48 листов");
        DeadlineTask report = new DeadlineTask("Сдать отчёт", "Добавить скриншоты", today.minusDays(3), today.plusDays(2));
        RecurringTask practice = new RecurringTask("Повторить Java", "Решить одну задачу", today.minusDays(1), "ежедневно", today);

        manager.addTask(task);
        manager.addTask(report);
        manager.addTask(practice);

        System.out.println(report.getTitle() + " до " + report.getDeadline());
        report.setDeadline(today.plusDays(4));
        System.out.println("Новый срок сдачи " + report.getDeadline());

        System.out.println("\nЗадачи по дате создания");
        manager.showTasks();

        manager.removeTask(task);
        System.out.println("\nПосле удаления задачи «" + task.getTitle() + "»");
        manager.showTasks();
        System.out.println("Всего создано задач: " + TaskManager.getCnt());
    }
}

class Task {
    private String title;
    private String description;
    private LocalDate created;

    public Task(String title, String description) {
        this(title, description, LocalDate.now());
    }

    public Task(String title, String description, LocalDate created) {
        this.title = title;
        this.description = description;
        this.created = created;
        TaskManager.cntNewTask();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getCreated() {
        return created;
    }

    public void setCreated(LocalDate created) {
        this.created = created;
    }

    @Override
    public String toString() {
        return created + " | " + title + " - " + description;
    }
}

class DeadlineTask extends Task {
    private LocalDate deadline;

    public DeadlineTask(String title, String description, LocalDate created, LocalDate deadline) {
        super(title, description, created);
        this.deadline = deadline;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    @Override
    public String toString() {
        return super.toString() + ". Срок сдачи " + deadline;
    }
}

class RecurringTask extends Task {
    private String interval;
    private LocalDate startDate;

    public RecurringTask(String title, String description, LocalDate created, String interval, LocalDate startDate) {
        super(title, description, created);
        this.interval = interval;
        this.startDate = startDate;
    }

    public String getInterval() {
        return interval;
    }

    public void setInterval(String interval) {
        this.interval = interval;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return super.toString() + ". Повторять " + interval + " с " + startDate;
    }
}

class TaskManager {
    private ArrayList<Task> tasks;
    private static int cnt = 0;

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    static void cntNewTask() {
        cnt++;
    }

    public static int getCnt() {
        return cnt;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void removeTask(Task task) {
        tasks.remove(task);
    }

    public void showTasks() {
        tasks.sort(Comparator.comparing(Task::getCreated));
        for (Task task : tasks) {
            System.out.println(task);
        }
    }
}
