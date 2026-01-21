package pl.kul.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.kul.backend.exception.locker.LockerAlreadyExistsException;
import pl.kul.backend.exception.locker.LockerDoesNotExistException;
import pl.kul.backend.exception.parcel.ParcelDoesNotExistException;
import pl.kul.backend.model.locker.Locker;
import pl.kul.backend.model.locker.LockerStatus;
import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.repository.LockerRepository;
import pl.kul.backend.repository.ParcelRepository;
import pl.kul.backend.utils.LockerFinder;

import java.util.List;
import java.util.Optional;

@Service
public class LockerService {
    private final LockerRepository lockerRepository;
    private final ParcelRepository parcelRepository;
    private final ParcelService parcelService;

    @Autowired
    public LockerService(LockerRepository lockerRepository, ParcelRepository parcelRepository, ParcelService parcelService) {
        this.lockerRepository = lockerRepository;
        this.parcelRepository = parcelRepository;
        this.parcelService = parcelService;
    }

    public List<Locker> getAll() {
        return lockerRepository.findAll();
    }

    public Optional<Locker> getById(int id) {
        if (!lockerRepository.existsById(id)) {
            throw new LockerDoesNotExistException(id);
        }
        return lockerRepository.findById(id);
    }

    public void addLocker(Locker locker) {
        int lockerId = locker.getId();

        if (lockerRepository.existsById(lockerId)) {
            throw new LockerAlreadyExistsException(lockerId);
        }

        lockerRepository.save(locker);
    }

    public void addParcelToLocker(int lockerId, String parcelId) {
        if (!lockerRepository.existsById(lockerId)) {
            throw new LockerDoesNotExistException(lockerId);
        }

        if (!parcelRepository.existsById(parcelId)) {
            throw new ParcelDoesNotExistException(parcelId);
        }

        Optional<Locker> lockerOptional = getById(lockerId);
        Optional<Parcel> parcelOptional = parcelService.getById(parcelId);

        if (lockerOptional.isPresent() && parcelOptional.isPresent()) {
            Locker locker = lockerOptional.get();
            Parcel parcel = parcelOptional.get();

            if (locker.hasSpace(parcel.getSize()) && isActive(locker.getStatus())) {
                List<Parcel> newParcels = locker.getParcels();
                newParcels.add(parcel);
                locker.setParcels(newParcels);

                lockerRepository.save(locker);
            }
        }
    }

    public void removeParcelFromLocker(String parcelId) {
        if (!parcelRepository.existsById(parcelId)) {
            throw new ParcelDoesNotExistException(parcelId);
        }

        List<Locker> lockers = getAll();
        Optional<Parcel> parcelOptional = parcelService.getById(parcelId);

        if (parcelOptional.isPresent()) {
            Parcel parcel = parcelOptional.get();

            Optional<Locker> lockerOptional = LockerFinder.findLockerContainingParcel(lockers, parcel);

            if (lockerOptional.isPresent()) {
                Locker locker = lockerOptional.get();

                if (isActive(locker.getStatus()) && containsParcel(locker, parcel)) {
                    List<Parcel> newParcels = locker.getParcels();
                    newParcels.remove(parcel);
                    locker.setParcels(newParcels);

                    lockerRepository.save(locker);
                }
            }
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
        if (!lockerRepository.existsById(id)) {
            throw new LockerDoesNotExistException(id);
        }

        Optional<Locker> lockerOptional = getById(id);

        if (lockerOptional.isPresent()) {
            Locker locker = lockerOptional.get();
            locker.setStatus(status);

            lockerRepository.save(locker);
        }
    }

    public void deleteById(int id) {
        if (!lockerRepository.existsById(id)) {
            throw new LockerDoesNotExistException(id);
        }
        lockerRepository.deleteById(id);
    }
}
