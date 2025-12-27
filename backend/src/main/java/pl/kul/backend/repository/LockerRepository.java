package pl.kul.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.kul.backend.model.locker.Locker;

public interface LockerRepository extends JpaRepository<Locker, Integer> {
    Locker getById(int id);
}
