package pl.kul.backend.service;

import dataFactory.ParcelTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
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
    void getById() {
        Parcel expectedParcel = ParcelTestData.createParcel();

        Mockito.when(parcelRepository.findById(expectedParcel.getId())).thenReturn(Optional.of(expectedParcel));

        Optional<Parcel> result = parcelService.getById(expectedParcel.getId());

        result.ifPresent(parcel -> assertThat(parcel)
                .isSameAs(expectedParcel));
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
    void updateStatus() {
        Parcel expectedParcel = ParcelTestData.createParcel();
        String expectedId = expectedParcel.getId();
        ParcelStatus newStatus = ParcelStatus.COLLECTED;

        Mockito.when(parcelRepository.findById(expectedId)).thenReturn(Optional.of(expectedParcel));

        parcelService.updateStatus(expectedId, newStatus);

        assertThat(expectedParcel.getStatus()).isEqualTo(newStatus);

        Mockito.verify(parcelRepository).save(expectedParcel);
    }

    @Test
    void deleteById() {
        Parcel expectedParcel = ParcelTestData.createParcel();
        String expectedId = expectedParcel.getId();

        parcelService.deleteById(expectedId);

        Mockito.verify(parcelRepository).deleteById(expectedId);
    }
}