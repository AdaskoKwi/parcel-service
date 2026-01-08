package dataFactory;

import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.model.parcel.ParcelSize;
import pl.kul.backend.model.parcel.ParcelStatus;
import pl.kul.backend.utils.ParcelIdGenerator;

import java.time.LocalDateTime;
import java.util.List;

public class ParcelTestData {
    private static final LocalDateTime dateTime = LocalDateTime.now();
    private static final ParcelIdGenerator idGenerator = new ParcelIdGenerator(dateTime);

    public static List<Parcel> createParcelList() {
        return List.of(
                new Parcel(idGenerator.generateId(), ParcelSize.SMALL, ParcelStatus.PENDING, "Adam Nowak", "Adam Nowakowski", true),
                new Parcel(idGenerator.generateId(), ParcelSize.MEDIUM, ParcelStatus.IN_TRANSIT, "Adam Nowak", "Adam Nowakowski", false),
                new Parcel(idGenerator.generateId(), ParcelSize.LARGE, ParcelStatus.SHIPPED, "Adam Nowak", "Adam Nowakowski", true)
        );
    }

    public static Parcel createParcel() {
        return new Parcel(
                idGenerator.generateId(),
                ParcelSize.SMALL,
                ParcelStatus.PENDING,
                "Adam Nowak",
                "Adam Nowakowski",
                true
        );
    }
}
