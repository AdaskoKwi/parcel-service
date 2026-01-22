package pl.kul.backend.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import pl.kul.backend.service.ParcelService;

@Component
public class ParcelStatusChangeScheduler {
    ParcelService parcelService;

    public ParcelStatusChangeScheduler(ParcelService parcelService) {
        this.parcelService = parcelService;
    }

    @Scheduled(cron = "*/30 * * * * *")
    public void changeStatuses() {
        parcelService.simulateStatusChanges(parcelService.getAll());
    }
}
