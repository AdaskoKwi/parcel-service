package pl.kul.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.kul.backend.exception.parcel.ParcelAlreadyExistsException;
import pl.kul.backend.exception.parcel.ParcelDoesNotExistException;
import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.model.parcel.ParcelStatus;
import pl.kul.backend.repository.ParcelRepository;
import pl.kul.backend.utils.ParcelIdGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ParcelService {
    private final ParcelRepository parcelRepository;

    @Autowired
    public ParcelService(ParcelRepository parcelRepository) {
        this.parcelRepository = parcelRepository;
    }

    public List<Parcel> getAll() {
        return parcelRepository.findAll();
    }

    public Optional<Parcel> getById(String id) {
        if (!parcelRepository.existsById(id)) {
            throw new ParcelDoesNotExistException(id);
        }

        return parcelRepository.findById(id);
    }

    public String addParcel(Parcel parcel) {
        ParcelIdGenerator idGenerator = new ParcelIdGenerator(LocalDateTime.now());
        String parcelId = idGenerator.generateId();

        parcel.setId(parcelId);

        if (parcelRepository.existsById(parcelId)) {
            throw new ParcelAlreadyExistsException(parcelId);
        }

        parcelRepository.save(parcel);

        return parcelId;
    }

    public void updateStatus(String id, ParcelStatus status) {
        if (!parcelRepository.existsById(id)) {
            throw new ParcelDoesNotExistException(id);
        }

        Optional<Parcel> parcel = getById(id);

        if (parcel.isPresent()) {
            parcel.get().setStatus(status);
            parcelRepository.save(parcel.get());
        }
    }

    public void deleteById(String id) {
        if (!parcelRepository.existsById(id)) {
            throw new ParcelDoesNotExistException(id);
        }
        parcelRepository.deleteById(id);
    }

    @Transactional
    public void simulateStatusChanges() {
        List<Parcel> parcels = getAll();

        for (Parcel p : parcels) {
            switch (p.getStatus()) {
                case PENDING -> p.setStatus(ParcelStatus.IN_TRANSIT);
                case IN_TRANSIT -> p.setStatus(ParcelStatus.SHIPPED);
            }
        }
    }
}
