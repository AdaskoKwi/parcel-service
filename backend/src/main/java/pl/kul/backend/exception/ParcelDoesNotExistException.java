package pl.kul.backend.exception;

public class ParcelDoesNotExistException extends RuntimeException {
    public ParcelDoesNotExistException(String id) {
        super("Parcel with " + id + " does not exist");
    }
}
