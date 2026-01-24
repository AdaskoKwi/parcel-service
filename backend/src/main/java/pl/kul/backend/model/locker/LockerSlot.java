package pl.kul.backend.model.locker;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pl.kul.backend.model.parcel.ParcelSize;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class LockerSlot {
    @Id
    @GeneratedValue
    private int id;

    @Enumerated(EnumType.STRING)
    private ParcelSize size;

    private int capacity;

    public LockerSlot(ParcelSize size, int capacity) {
        this.size = size;
        this.capacity = capacity;
    }
}
