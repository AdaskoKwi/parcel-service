package pl.kul.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pl.kul.backend.DTO.LockerDTO;
import pl.kul.backend.DTO.LockerIdAndParcelIdDTO;
import pl.kul.backend.DTO.ParcelIdDTO;
import pl.kul.backend.model.locker.Locker;
import pl.kul.backend.model.locker.LockerSlot;
import pl.kul.backend.model.locker.LockerStatus;
import pl.kul.backend.service.LockerService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/lockers")
public class LockerController {
    LockerService lockerService;

    @Autowired
    public LockerController(LockerService lockerService) {
        this.lockerService = lockerService;
    }

    @GetMapping("/")
    public List<Locker> getAll() {
        return lockerService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Locker> getById(@PathVariable int id) {
        return lockerService.getById(id);
    }

    @GetMapping("/by-parcel/{parcelId}")
    public Optional<Locker> getByParcelId(@PathVariable String parcelId) {
        return lockerService.getByParcelId(parcelId);
    }

    @PostMapping("/add")
    public void addLocker(@RequestBody LockerDTO dto) {
        Locker locker = new Locker();

        locker.setStatus(dto.status());
        locker.setLocation(dto.location());

        dto.slots().forEach(s -> {
            LockerSlot slot = new LockerSlot();
            slot.setSize(s.size());
            slot.setCapacity(s.capacity());
            locker.getSlots().add(slot);
        });
        lockerService.addLocker(locker);
    }

    @PutMapping("/add/{lockerId}")
    public void addParcelToLocker(@PathVariable int lockerId, @RequestBody ParcelIdDTO dto) {
        lockerService.addParcelToLocker(lockerId, dto.parcelId());
    }

    @PutMapping("/remove/{parcelId}")
    public void removeParcelFromLocker(@PathVariable String parcelId) {
        lockerService.removeParcelFromLocker(parcelId);
    }

    @PutMapping("/redirect")
    public void redirectParcel(@RequestBody LockerIdAndParcelIdDTO lockerIdAndParcelIdDTO) {
        int newLockerId = lockerIdAndParcelIdDTO.lockerId();
        String parcelId = lockerIdAndParcelIdDTO.parcelId();

        lockerService.redirectParcel(newLockerId, parcelId);
    }

    @PutMapping("/status/{id}")
    public void updateLockerStatus(@PathVariable int id, @RequestBody LockerStatus status) {
        lockerService.updateLockerStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable int id) {
        lockerService.deleteById(id);
    }
}
