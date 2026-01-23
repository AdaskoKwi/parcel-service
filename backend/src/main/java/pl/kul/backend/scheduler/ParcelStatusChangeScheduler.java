package pl.kul.backend.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.kul.backend.service.ParcelService;

@Component
@RequiredArgsConstructor
public class ParcelStatusChangeScheduler {
    private final ParcelService parcelService;

    @Scheduled(cron = "*/30 * * * * *")
    @Transactional
    public void changeStatuses() {
        parcelService.simulateStatusChanges(parcelService.getAll());
    }
}
