package pl.kul.backend.exception.locker;

public class LockerDoesNotExistException extends RuntimeException {
    public LockerDoesNotExistException(int id) {
        super("Parcel with an id of: " + id + " does not exist");
    }
}
