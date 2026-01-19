package pl.kul.backend.model.parcel;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Parcel {
    @Id
    String id;

    ParcelSize size;
    ParcelStatus status;

    String sender;
    String receiver;

    @JsonProperty("isFragile")
    Boolean isFragile;
}
