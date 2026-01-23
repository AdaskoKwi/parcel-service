package pl.kul.backend.service;

import dataFactory.ParcelTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.kul.backend.exception.parcel.ParcelAlreadyExistsException;
import pl.kul.backend.exception.parcel.ParcelDoesNotExistException;
import pl.kul.backend.model.parcel.Parcel;
import pl.kul.backend.model.parcel.ParcelStatus;
import pl.kul.backend.repository.ParcelRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class ParcelServiceTest {
    @Mock
    private ParcelRepository parcelRepository;

    @InjectMocks
    private ParcelService parcelService;

    @Test
    void getAll() {
        List<Parcel> expectedParcels = ParcelTestData.createParcelList();

        Mockito.when(parcelRepository.findAll()).thenReturn(expectedParcels);

        List<Parcel> result = parcelService.getAll();

        assertThat(result)
                .hasSize(3)
                .containsExactlyElementsOf(expectedParcels);
    }

    @Test
    void getAll_shouldReturnEmptyList_whenNoParcelsFound() {
        Mockito.when(parcelRepository.findAll()).thenReturn(List.of());

        List<Parcel> result = parcelService.getAll();

        assertThat(result).isEmpty();
    }

    @Test
    void getById() {
        Parcel expectedParcel = ParcelTestData.createParcel();

        Mockito.when(parcelRepository.existsById(expectedParcel.getId())).thenReturn(true);
        Mockito.when(parcelRepository.findById(expectedParcel.getId())).thenReturn(Optional.of(expectedParcel));

        Optional<Parcel> result = parcelService.getById(expectedParcel.getId());

        result.ifPresent(parcel -> assertThat(parcel)
                .isSameAs(expectedParcel));
    }

    @Test
    void getById_shouldThrowException_whenPackageDoesNotExist() {
        String nonExistentId = "ididididi";

        assertThatThrownBy(() -> parcelService.getById(nonExistentId))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining(nonExistentId);
    }

    @Test
    void addParcel() {
        Parcel inputParcel = ParcelTestData.createParcel();

        Mockito.when(parcelRepository.save(any(Parcel.class))).thenAnswer(invocation -> invocation.getArgument(0));

        String resultId = parcelService.addParcel(inputParcel);

        assertThat(resultId).isNotNull();

        ArgumentCaptor<Parcel> captor = ArgumentCaptor.forClass(Parcel.class);
        Mockito.verify(parcelRepository).save(captor.capture());

        assertThat(captor.getValue().getId()).isEqualTo(resultId);
    }

    @Test
    void addParcel_shouldThrowException_whenParcelWithSameIdExists() {
        Parcel inputParcel = ParcelTestData.createParcel();

        Mockito.when(parcelRepository.existsById(any())).thenReturn(true);

        assertThatThrownBy(() -> parcelService.addParcel(inputParcel))
                .isInstanceOf(ParcelAlreadyExistsException.class)
                .hasMessageContaining(inputParcel.getId());

        Mockito.verify(parcelRepository, Mockito.never()).save(any());
    }

    @Test
    void updateStatus() {
        Parcel expectedParcel = ParcelTestData.createParcel();
        String expectedId = expectedParcel.getId();
        ParcelStatus newStatus = ParcelStatus.COLLECTED;

        Mockito.when(parcelRepository.existsById(expectedId)).thenReturn(true);
        Mockito.when(parcelRepository.findById(expectedId)).thenReturn(Optional.of(expectedParcel));

        parcelService.updateStatus(expectedId, newStatus);

        assertThat(expectedParcel.getStatus()).isEqualTo(newStatus);

        Mockito.verify(parcelRepository).save(expectedParcel);
    }

    @Test
    void updateStatus_shouldThrowException_whenParcelNotFound() {
        String nonExistentId = "ididididi";
        ParcelStatus newStatus = ParcelStatus.COLLECTED;

        assertThatThrownBy(() -> parcelService.updateStatus(nonExistentId, newStatus))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining(nonExistentId);

        Mockito.verify(parcelRepository, Mockito.never()).save(any(Parcel.class));
    }

    @Test
    void deleteById() {
        Parcel expectedParcel = ParcelTestData.createParcel();
        String expectedId = expectedParcel.getId();

        Mockito.when(parcelRepository.existsById(expectedId)).thenReturn(true);
        parcelService.deleteById(expectedId);

        Mockito.verify(parcelRepository).deleteById(expectedId);
    }

    @Test
    void deleteById_shouldThrowException_whenParcelNotFound() {
        String nonExistentId = "ididididi";

        assertThatThrownBy(() -> parcelService.deleteById(nonExistentId))
                .isInstanceOf(ParcelDoesNotExistException.class)
                .hasMessageContaining(nonExistentId);

        Mockito.verify(parcelRepository, Mockito.never()).deleteById(nonExistentId);
    }

    @Test
    void simulateStatusChange() {
        List<Parcel> parcels = ParcelTestData.createParcelList();

        parcelService.simulateStatusChanges(parcels);

//        Pierwsza paczka ma PENDING -> IN_TRANSIT, druga IN_TRANSIT -> SHIPPED, a
//        trzecia ma status SHIPPED, którego scheduler ma nie zmieniać
        assertThat(parcels.getFirst().getStatus().equals(ParcelStatus.IN_TRANSIT));
        assertThat(parcels.get(1).getStatus().equals(ParcelStatus.SHIPPED));
        assertThat(parcels.getLast().getStatus().equals(ParcelStatus.SHIPPED));
    }
}