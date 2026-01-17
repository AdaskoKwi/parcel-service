package dataFactory;

import pl.kul.backend.model.locker.Locker;
import pl.kul.backend.model.locker.LockerSlot;
import pl.kul.backend.model.locker.LockerStatus;
import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.model.parcel.ParcelSize;

import java.util.ArrayList;
import java.util.List;

public class LockerTestData {
    public static List<Locker> createLockerList() {
        return List.of(
                createLocker(1),
                createLocker(2),
                createLocker(3)
        );
    }

    public static Locker createLocker(int id) {
        return new Locker(
                id,
                LockerStatus.ACTIVE,
                "ul. Lipowa 13, 20-120 Lublin",
                new ArrayList<Parcel>(),
                List.of(
                        new LockerSlot(1, ParcelSize.SMALL, 20),
                        new LockerSlot(2, ParcelSize.MEDIUM, 10),
                        new LockerSlot(3, ParcelSize.LARGE, 5)
                )
        );
    }
}
