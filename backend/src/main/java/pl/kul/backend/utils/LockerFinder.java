package pl.kul.backend.utils;

import pl.kul.backend.model.locker.Locker;
import pl.kul.backend.model.parcel.Parcel;

import java.util.List;
import java.util.Optional;

public class LockerFinder {
    public static Optional<Locker> findLockerContainingParcel(List<Locker> lockers, Parcel parcel) {
        return lockers.stream()
                .filter(locker -> locker.getParcels().contains(parcel))
                .findFirst();
    }
}
