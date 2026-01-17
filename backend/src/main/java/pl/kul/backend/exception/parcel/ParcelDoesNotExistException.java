package pl.kul.backend.exception.parcel;

public class ParcelDoesNotExistException extends RuntimeException {
    public ParcelDoesNotExistException(String id) {
        super("Parcel with an id of: " + id + " does not exist");
    }
}
