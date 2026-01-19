package pl.kul.backend.DTO;

import pl.kul.backend.model.parcel.ParcelSize;
import pl.kul.backend.model.parcel.ParcelStatus;

public record ParcelDTO(
        ParcelSize size,
        ParcelStatus status,
        String sender,
        String receiver,
        Boolean isFragile
) {
}
