package pl.kul.backend.utils;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ParcelIdGeneratorTest {
    LocalDateTime dateTime;
    ParcelIdGenerator idGenerator = new ParcelIdGenerator(dateTime);

    @Test
    void generateId() {
        idGenerator.setDateTime(LocalDateTime.of(2025, 12, 27, 20, 5, 34, 423));
        String testId = "20251227200534000000423";

        assertEquals(testId, idGenerator.generateId());
    }
}