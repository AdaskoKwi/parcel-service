package pl.kul.backend.utils;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ParcelIdGenerator {
    LocalDateTime dateTime;

    public ParcelIdGenerator(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String generateId() {
        return dateTime.toString().replaceAll("[-T:.]", "");
    }
}
