package pl.kul.backend.exception.parcel;

public class ParcelAlreadyExistsException extends RuntimeException {
    public ParcelAlreadyExistsException(String id) {
        super("Parcel with an id of: " + id + " already exists");
    }
}
