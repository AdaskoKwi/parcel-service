package pl.kul.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.kul.backend.model.parcel.Parcel;

public interface ParcelRepository extends JpaRepository<Parcel, String> {
    Parcel getById(String id);
}
