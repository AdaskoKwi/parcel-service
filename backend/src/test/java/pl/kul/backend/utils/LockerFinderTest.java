package pl.kul.backend.utils;

import dataFactory.LockerTestData;
import dataFactory.ParcelTestData;
import org.junit.jupiter.api.Test;
import pl.kul.backend.model.locker.Locker;
import pl.kul.backend.model.parcel.Parcel;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

class LockerFinderTest {

    @Test
    void findLockerContainingParcel() {
        List<Locker> lockers = LockerTestData.createLockerList();
        List<Parcel> parcels = ParcelTestData.createParcelList();

        Parcel parcelToFind = parcels.getFirst();

        Locker expectedLocker = lockers.getLast();
        expectedLocker.setParcels(parcels);

        Optional<Locker> result = LockerFinder.findLockerContainingParcel(lockers, parcelToFind);

        result.ifPresent(locker -> assertThat(locker)
                .isSameAs(expectedLocker));
    }
}