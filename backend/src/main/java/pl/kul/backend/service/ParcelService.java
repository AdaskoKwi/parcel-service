package pl.kul.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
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
    private final ParcelIdGenerator idGenerator = new ParcelIdGenerator(LocalDateTime.now());

    @Autowired
    public ParcelService(ParcelRepository parcelRepository) {
        this.parcelRepository = parcelRepository;
    }

    public List<Parcel> getAll() {
        return parcelRepository.findAll();
    }

    public Optional<Parcel> getById(String id) {
        return parcelRepository.findById(id);
    }

    public String addParcel(Parcel parcel) {
        String parcelId = idGenerator.generateId();

        parcel.setId(parcelId);
        parcelRepository.save(parcel);

        return parcelId;
    }

    public void updateStatus(String id, ParcelStatus status) {
        Optional<Parcel> parcel = getById(id);

        if (parcel.isPresent()) {
            parcel.get().setStatus(status);
            parcelRepository.save(parcel.get());
        }
    }

    public void deleteById(String id) {
        parcelRepository.deleteById(id);
    }
}
