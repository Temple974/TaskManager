package TaskManager.model;

public class EmailNotFound extends RuntimeException {
    public EmailNotFound(String email) {
        super("email совпадает");
    }
}
