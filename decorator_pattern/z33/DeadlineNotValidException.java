package z33;

public class DeadlineNotValidException extends RuntimeException {
    public DeadlineNotValidException(String message) {
        super(message);
    }
}
