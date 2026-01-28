package pl.kul.backend.exception.locker;

public class LockerDoesNotExistException extends RuntimeException {
    public LockerDoesNotExistException(int id) {
        super("Locker with an id of: " + id + " does not exist");
    }
}
