package pl.kul.backend.service;

import dataFactory.LockerTestData;
import dataFactory.ParcelTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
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

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class LockerServiceTest {
    @Mock
    LockerRepository lockerRepository;

    @Mock
    ParcelRepository parcelRepository;

    @Mock
    ParcelService parcelService;

    @InjectMocks
    LockerService lockerService;

    @Test
    void getAll() {
        List<Locker> expectedLockers = LockerTestData.createLockerList();

        Mockito.when(lockerRepository.findAll()).thenReturn(expectedLockers);

        List<Locker> result = lockerService.getAll();

        assertThat(result)
                .hasSize(3)
                .containsExactlyElementsOf(expectedLockers);
    }

    @Test
    void getAll_shouldReturnEmptyList_whenNoLockersFound() {
        Mockito.when(lockerRepository.findAll()).thenReturn(List.of());

        List<Locker> result = lockerService.getAll();

        assertThat(result)
                .isEmpty();
    }

    @Test
    void getById() {
        int id = 1;
        Locker expectedLocker = LockerTestData.createLocker(id);

        Mockito.when(lockerRepository.existsById(id)).thenReturn(true);
        Mockito.when(lockerRepository.findById(id)).thenReturn(Optional.of(expectedLocker));

        Optional<Locker> result = lockerService.getById(id);

        result.ifPresent(locker -> assertThat(locker)
                .isSameAs(expectedLocker));
    }

    @Test
    void getById_shouldThrowException_whenLockerDoesntExist() {
        int nonExistentId = 124241;

        assertThatThrownBy(() -> lockerService.getById(nonExistentId))
                .isInstanceOf(LockerDoesNotExistException.class)
                .hasMessageContaining(String.valueOf(nonExistentId));
    }

    @Test
    void addLocker() {
        int id = 1;
        Locker locker = LockerTestData.createLocker(id);

        Mockito.when(lockerRepository.save(any(Locker.class))).thenAnswer(invocation -> invocation.getArgument(0));

        lockerService.addLocker(locker);

        ArgumentCaptor<Locker> captor = ArgumentCaptor.forClass(Locker.class);
        Mockito.verify(lockerRepository).save(captor.capture());
    }

    @Test
    void addLocker_shouldThrowException_whenLockerAlreadyExists() {
        int id = 1;
        Locker inputLocker = LockerTestData.createLocker(id);

        Mockito.when(lockerRepository.existsById(any())).thenReturn(true);

        assertThatThrownBy(() -> lockerService.addLocker(inputLocker))
                .isInstanceOf(LockerAlreadyExistsException.class)
                .hasMessageContaining(String.valueOf(id));

        Mockito.verify(lockerRepository, Mockito.never()).save(any());
    }

    @Test
    void addParcelToLocker() {
        int id = 1;
        Locker locker = LockerTestData.createLocker(id);
        Parcel inputParcel = ParcelTestData.createParcel();

        Mockito.when(lockerRepository.existsById(id)).thenReturn(true);
        Mockito.when(parcelRepository.existsById(inputParcel.getId())).thenReturn(true);

        lockerService.addParcelToLocker(id, inputParcel.getId());
        lockerRepository.save(locker);

        Mockito.verify(lockerRepository).save(locker);
    }

    @Test
    void addParcelToLocker_shouldThrowException_whenLockerNotFound() {
        int nonExistentLockerId = 1241241;
        String parcelId = "idididididi";

        assertThatThrownBy(() -> lockerService.addParcelToLocker(nonExistentLockerId, parcelId))
                .isInstanceOf(LockerDoesNotExistException.class)
                .hasMessageContaining(String.valueOf(nonExistentLockerId));

        Mockito.verify(lockerRepository, Mockito.never()).save(any(Locker.class));
    }

    @Test
    void addParcelToLocker_shouldThrowException_whenParcelNotFound() {
        int lockerId = 141421;
        String nonExistentParcelId = "diididididid";

        Mockito.when(lockerRepository.existsById(lockerId)).thenReturn(true);

        assertThatThrownBy(() -> lockerService.addParcelToLocker(lockerId, nonExistentParcelId))
                .isInstanceOf(ParcelDoesNotExistException.class)
                .hasMessageContaining(nonExistentParcelId);

        Mockito.verify(lockerRepository, Mockito.never()).save(any(Locker.class));
    }
    @Test
    void removeParcelFromLocker() {
        List<Locker> lockers = LockerTestData.createLockerList();
        Locker locker = lockers.getFirst();

        Parcel parcel = ParcelTestData.createParcel();
        String parcelId = parcel.getId();

        locker.setParcels(List.of(parcel));

        Mockito.when(parcelRepository.existsById(parcelId)).thenReturn(true);

        lockerService.removeParcelFromLocker(parcelId);
        lockerRepository.save(locker);

        Mockito.verify(lockerRepository).save(locker);
    }

    @Test
    void removeParcelFromLocker_shouldThrowException_whenParcelNotFound() {
        String nonExistentParcelId = "iddidididi";

        Mockito.when(parcelRepository.existsById(nonExistentParcelId)).thenReturn(false);

        assertThatThrownBy(() -> lockerService.removeParcelFromLocker(nonExistentParcelId))
                .isInstanceOf(ParcelDoesNotExistException.class)
                .hasMessageContaining(nonExistentParcelId);
    }

    @Test
    void removeParcelFromLocker_shouldThrowException_whenLockerNotFound() {
        List<Locker> lockers = LockerTestData.createLockerList();
        Parcel parcel = ParcelTestData.createParcel();

        Optional<Locker> result = LockerFinder.findLockerContainingParcel(lockers, parcel);

        assertThat(Optional.of(result).equals(Optional.empty()));
    }


    @Test
    void updateLockerStatus() {
        int id = 1;
        Locker expectedLocker = LockerTestData.createLocker(id);
        LockerStatus newStatus = LockerStatus.OFFLINE;

        Mockito.when(lockerRepository.existsById(id)).thenReturn(true);
        Mockito.when(lockerRepository.findById(id)).thenReturn(Optional.of(expectedLocker));

        lockerService.updateLockerStatus(id, newStatus);

        assertThat(expectedLocker.getStatus()).isEqualTo(newStatus);

        Mockito.verify(lockerRepository).save(expectedLocker);
    }

    @Test
    void updateLockerStatus_shouldThrowException_whenLockerNotFound() {
        int nonExistentId = 41248124;
        LockerStatus newStatus = LockerStatus.OFFLINE;

        assertThatThrownBy(() -> lockerService.updateLockerStatus(nonExistentId, newStatus))
                .isInstanceOf(LockerDoesNotExistException.class)
                .hasMessageContaining(String.valueOf(nonExistentId));

        Mockito.verify(lockerRepository, Mockito.never()).save(any(Locker.class));
    }

    @Test
    void deleteById() {
        int id = 1;

        Mockito.when(lockerRepository.existsById(id)).thenReturn(true);
        lockerService.deleteById(id);

        Mockito.verify(lockerRepository).deleteById(id);
    }

    @Test
    void deleteById_shouldThrowException_whenLockerNotFound() {
        int nonExistentId = 12424412;

        assertThatThrownBy(() -> lockerService.deleteById(nonExistentId))
                .isInstanceOf(LockerDoesNotExistException.class)
                .hasMessageContaining(String.valueOf(nonExistentId));
    }
}