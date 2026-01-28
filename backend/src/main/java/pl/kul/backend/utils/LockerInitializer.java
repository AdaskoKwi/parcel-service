package pl.kul.backend.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.kul.backend.model.locker.Locker;
import pl.kul.backend.model.locker.LockerSlot;
import pl.kul.backend.model.locker.LockerStatus;
import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.model.parcel.ParcelSize;
import pl.kul.backend.repository.LockerRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@Component
public class LockerInitializer implements CommandLineRunner {
    private final LockerRepository lockerRepository;

    @Autowired
    public LockerInitializer(LockerRepository lockerRepository) {
        this.lockerRepository = lockerRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (lockerRepository.count() == 0) {
            List<Locker> lockers = new ArrayList<Locker>();
            lockers.add(
                    new Locker(
                            LockerStatus.ACTIVE,
                            "ul. Lipowa 13, 20-120 Lublin",
                            new ArrayList<Parcel>(),
                            new ArrayList<LockerSlot>()
            ));
            lockers.add(
                    new Locker(
                            LockerStatus.ACTIVE,
                            "ul. Nadbystrzycka 8, 20-618 Lublin",
                            new ArrayList<Parcel>(),
                            new ArrayList<LockerSlot>()
                    )
            );
            lockers.add(new Locker(
                    LockerStatus.MAINTENANCE,
                    "ul. Krochmalna 8A, 20-401 Lublin",
                    new ArrayList<Parcel>(),
                    new ArrayList<LockerSlot>()
            ));

            Function<Locker, List<LockerSlot>> createSlots = locker -> {
                List<LockerSlot> slots = List.of(
                        new LockerSlot(ParcelSize.SMALL, 20),
                        new LockerSlot(ParcelSize.MEDIUM, 10),
                        new LockerSlot(ParcelSize.LARGE, 5)
                );
                return slots;
            };

            lockers.forEach(locker -> {
                locker.setSlots(createSlots.apply(locker));
                lockerRepository.save(locker);
            });
        }

        lockerRepository.findAll().forEach(System.out::println);
        System.out.println("METODA RUN TUTAJ!!!!!!!!!!!!!!!!!");
    }
}
