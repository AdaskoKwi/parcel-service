package pl.kul.backend.DTO;

import pl.kul.backend.model.parcel.ParcelSize;

public record LockerSlotDto(
        ParcelSize size,
        int capacity
) {
}
