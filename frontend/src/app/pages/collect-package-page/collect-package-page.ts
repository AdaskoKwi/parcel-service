import {Component, computed, inject, signal} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {ParcelService} from '../../services/parcel/parcel-service';
import {Parcel} from '../../model/parcel';
import {LockerService} from '../../services/locker/locker-service';
import {firstValueFrom} from 'rxjs';
import {AlertPopup} from '../../components/alert-popup/alert-popup';

@Component({
  selector: 'app-collect-package-page',
    imports: [
        FormsModule,
        AlertPopup
    ],
  templateUrl: './collect-package-page.html',
  styleUrl: './collect-package-page.css',
})
export class CollectPackagePage {
    private parcelService = inject(ParcelService);
    private lockerService = inject(LockerService);

    isPopupOpen = signal(false);
    popupMessage = signal('');

    parcel = signal<Parcel | undefined>(undefined);
    parcelIdSignal = signal<string>("")

    async handleParcelCollection() {
        await this.loadParcel(this.parcelIdSignal());

        if (this.parcel()?.status === "SHIPPED") {
            this.parcelService.updateStatus(this.parcelIdSignal(), "COLLECTED").subscribe();
            this.lockerService.removeParcelFromLocker(this.parcelIdSignal()).subscribe();

            this.setPopupData(`Paczka o numerze : ${this.parcelIdSignal()} została pomyślnie odebrana`, true);
        } else {
            this.setPopupData('Paczka musi być w paczkomacie by można było ją odebrać', true);
        }

        this.parcel.set(undefined);
        this.parcelIdSignal.set('');
    }

    async loadParcel(id: string) {
        try {
            const parcel = await firstValueFrom(this.parcelService.getById(id));
            this.parcel.set(parcel);
        } catch (e) {
            console.error(e);
            this.parcel.set(undefined);
        }
    }

    private setPopupData(message: string, isOpen: boolean) {
        this.popupMessage.set(message);
        this.isPopupOpen.set(isOpen);
    }

    hasDigitsOnly = computed(() => /^\d+$/.test(this.parcelIdSignal()));
    isCorrectLength = computed(() => this.parcelIdSignal().length === 23);

    isInvalid = computed(() => !this.hasDigitsOnly() || !this.isCorrectLength())
}
