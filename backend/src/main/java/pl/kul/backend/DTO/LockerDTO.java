package pl.kul.backend.DTO;

import pl.kul.backend.model.locker.LockerStatus;

import java.util.List;

public record LockerDTO(
        LockerStatus status,
        String location,
        List<LockerSlotDto> slots
) {
}
