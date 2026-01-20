package pl.kul.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pl.kul.backend.DTO.ParcelDTO;
import pl.kul.backend.DTO.ParcelStatusDTO;
import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.service.ParcelService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/parcels")
public class ParcelController {
    ParcelService parcelService;

    @Autowired
    public ParcelController(ParcelService parcelService) {
        this.parcelService = parcelService;
    }

    @GetMapping("/")
    public List<Parcel> getAll() {
        return parcelService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Parcel> getById(@PathVariable String id) {
        return parcelService.getById(id);
    }

    @PostMapping("/add")
    public String addParcel(@RequestBody ParcelDTO dto) {
        Parcel parcel = new Parcel();

        parcel.setSize(dto.size());
        parcel.setStatus(dto.status());
        parcel.setSender(dto.sender());
        parcel.setReceiver(dto.receiver());
        parcel.setIsFragile(dto.isFragile());

        return parcelService.addParcel(parcel);
    }

    @PutMapping("/status/{id}")
    public void updateStatus(@PathVariable String id, @RequestBody ParcelStatusDTO statusDTO) {
        parcelService.updateStatus(id, statusDTO.status());
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable String id) {
        parcelService.deleteById(id);
    }
}
