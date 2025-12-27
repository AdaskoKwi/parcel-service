package pl.kul.backend.model.parcel;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import pl.kul.backend.model.locker.Locker;

@Data
@Entity
public class Parcel {
    @Id
    String id;

    @ManyToOne
    @JoinColumn(name = "locker_id")
    Locker locker;

    ParcelSize size;
    ParcelStatus status;

    String sender;
    String receiver;

    boolean isFragile;
}
