package pl.kul.backend.exception.locker;

public class LockerAlreadyExistsException extends RuntimeException {
    public LockerAlreadyExistsException(int id) {
        super("Parcel with an id of" + id + " already exists");
    }
}
