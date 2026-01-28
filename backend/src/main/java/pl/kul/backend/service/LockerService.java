package pl.kul.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.kul.backend.exception.locker.LockerAlreadyExistsException;
import pl.kul.backend.exception.locker.LockerDoesNotExistException;
import pl.kul.backend.exception.parcel.ParcelDoesNotExistException;
import pl.kul.backend.model.locker.Locker;
import pl.kul.backend.model.locker.LockerStatus;
import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.model.parcel.ParcelStatus;
import pl.kul.backend.repository.LockerRepository;
import pl.kul.backend.utils.LockerFinder;

import java.util.List;
import java.util.Optional;

@Service
public class LockerService {
    private final LockerRepository lockerRepository;
    private final ParcelService parcelService;

    @Autowired
    public LockerService(LockerRepository lockerRepository, ParcelService parcelService) {
        this.lockerRepository = lockerRepository;
        this.parcelService = parcelService;
    }

    public List<Locker> getAll() {
        return lockerRepository.findAll();
    }

    public Optional<Locker> getById(int id) {
        Locker locker = lockerRepository.findById(id)
                .orElseThrow(() -> new LockerDoesNotExistException(id));

        return Optional.of(locker);
    }

    public Optional<Locker> getByParcelId(String parcelId) {
        List<Locker> lockers = getAll();
        Parcel parcel = parcelService.getById(parcelId)
                .orElseThrow(() -> new ParcelDoesNotExistException(parcelId));

        return LockerFinder.findLockerContainingParcel(lockers, parcel);
    }

    public void addLocker(Locker locker) {
        int lockerId = locker.getId();

        if (lockerRepository.existsById(lockerId)) {
            throw new LockerAlreadyExistsException(lockerId);
        }

        lockerRepository.save(locker);
    }

    public void addParcelToLocker(int lockerId, String parcelId) {
        Parcel parcel = parcelService.getById(parcelId)
                .orElseThrow(() -> new ParcelDoesNotExistException(parcelId));
        Locker locker = getById(lockerId)
                .orElseThrow(() -> new LockerDoesNotExistException(lockerId));

        if (locker.hasSpace(parcel.getSize()) && isActive(locker.getStatus())) {
            List<Parcel> newParcels = locker.getParcels();
            newParcels.add(parcel);
            locker.setParcels(newParcels);

            lockerRepository.save(locker);
        }
    }

    public void removeParcelFromLocker(String parcelId) {
        List<Locker> lockers = getAll();

        Parcel parcel = parcelService.getById(parcelId)
                .orElseThrow(() -> new ParcelDoesNotExistException(parcelId));
        Locker locker = LockerFinder.findLockerContainingParcel(lockers, parcel)
                .orElseThrow(() -> new LockerDoesNotExistException(-1));

        if (isActive(locker.getStatus()) && containsParcel(locker, parcel)) {
            List<Parcel> newParcels = locker.getParcels();
            newParcels.remove(parcel);
            locker.setParcels(newParcels);

            lockerRepository.save(locker);
        }
    }

    public void redirectParcel(int newLockerId, String parcelId) {
        Parcel parcel = parcelService.getById(parcelId)
                .orElseThrow(() -> new ParcelDoesNotExistException(parcelId));

        if (!parcel.getStatus().equals(ParcelStatus.COLLECTED)) {
            parcelService.updateStatus(parcelId, ParcelStatus.PENDING);

            removeParcelFromLocker(parcelId);
            addParcelToLocker(newLockerId, parcelId);
        }
    }

    private boolean containsParcel(Locker locker, Parcel parcel) {
        List<Parcel> parcels = locker.getParcels();

        return parcels.contains(parcel);
    }

    private boolean isActive(LockerStatus status) {
        return status.equals(LockerStatus.ACTIVE);
    }

    public void updateLockerStatus(int id, LockerStatus status) {
        Locker locker = getById(id)
                .orElseThrow(() -> new LockerDoesNotExistException(id));

        locker.setStatus(status);

        lockerRepository.save(locker);
    }

    public void deleteById(int id) {
        if (!lockerRepository.existsById(id)) {
            throw new LockerDoesNotExistException(id);
        }
        lockerRepository.deleteById(id);
    }
}
