package pl.kul.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.kul.backend.model.locker.Locker;
import pl.kul.backend.model.locker.LockerStatus;
import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.repository.LockerRepository;
import pl.kul.backend.repository.ParcelRepository;

import java.util.List;

@Service
public class LockerService {
    private final LockerRepository lockerRepository;
    private final ParcelRepository parcelRepository;

    @Autowired
    public LockerService(LockerRepository lockerRepository, ParcelRepository parcelRepository) {
        this.lockerRepository = lockerRepository;
        this.parcelRepository = parcelRepository;
    }

    public List<Locker> getAll() {
        return lockerRepository.findAll();
    }

    public Locker getById(int id) {
        return lockerRepository.getById(id);
    }

    public void addLocker(Locker locker) {
        lockerRepository.save(locker);
    }

    public void addParcelToLocker(int lockerId, String parcelId) {
        Locker locker = getById(lockerId);
        Parcel parcel = parcelRepository.getById(parcelId);

        if (locker.hasSpace(parcel.getSize()) && isActive(locker.getStatus())) {
            List<Parcel> newParcels = locker.getParcels();
            newParcels.add(parcel);
            locker.setParcels(newParcels);

            lockerRepository.save(locker);
        }
    }

    private boolean isActive(LockerStatus status) {
        return status.equals(LockerStatus.ACTIVE);
    }

    public void updateLockerStatus(int id, LockerStatus status) {
        Locker locker = getById(id);
        locker.setStatus(status);

        lockerRepository.save(locker);
    }

    public void deleteById(int id) {
        lockerRepository.deleteById(id);
    }
}
