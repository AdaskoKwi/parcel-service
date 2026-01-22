package pl.kul.backend.exception.locker;

public class LockerAlreadyExistsException extends RuntimeException {
    public LockerAlreadyExistsException(int id) {
        super("Locker with an id of: " + id + " already exists");
    }
}
