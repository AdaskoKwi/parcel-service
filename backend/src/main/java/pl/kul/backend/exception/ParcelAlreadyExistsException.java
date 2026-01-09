package pl.kul.backend.exception;

public class ParcelAlreadyExistsException extends RuntimeException {
    public ParcelAlreadyExistsException(String id) {
        super("Parcel with " + id + " already exists");
    }
}
