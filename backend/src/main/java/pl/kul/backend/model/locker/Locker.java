package pl.kul.backend.model.locker;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.model.parcel.ParcelSize;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Locker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LockerStatus status;
    private String location;

    @OneToMany(mappedBy = "locker")
    private List<Parcel> parcels = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LockerSlot> slots = new ArrayList<>();

    public boolean hasSpace(ParcelSize size) {
        long count = parcels.stream()
                .filter(p -> p.getSize() == size)
                .count();

        int capacity = slots.stream()
                .filter(s -> s.getSize() == size)
                .findFirst()
                .orElseThrow().getCapacity();

        return count < capacity;
    }
}
