package TaskManager.model;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(Long id) {
        super("сотрудник с id " + id + " не найден");
    }
}
