import {Component, computed, inject, model, signal} from '@angular/core';
import {Router} from '@angular/router';
import {FormsModule} from '@angular/forms';
import {ParcelService} from '../../services/parcel/parcel-service';
import {firstValueFrom} from 'rxjs';
import {Parcel} from '../../model/parcel';
import {AlertPopup} from '../../components/alert-popup/alert-popup';

@Component({
  selector: 'app-track-package-page',
    imports: [
        FormsModule,
        AlertPopup
    ],
  templateUrl: './track-package-page.html',
  styleUrl: './track-package-page.css',
})
export class TrackPackagePage {
    private parcelService = inject(ParcelService);
    private router = inject(Router);

    isPopupOpen = signal(false);
    popupMessage = signal('');

    parcel = signal<Parcel | undefined>(undefined);
    packageIdSignal = model<string>("")

    async handleParcelIdSubmit() {
        await this.loadParcel(this.packageIdSignal());

        console.log(`Parcel is now: ${this.parcel()}`);

        if (this.parcel() === undefined) {
            this.setPopupData('Nie znaleziono przesyłki o podanym numerze', true);
        } else {
            await this.router.navigate(['/track', this.packageIdSignal()])
        }

        this.parcel.set(undefined);
        this.packageIdSignal.set('');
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

    hasDigitsOnly = computed(() => /^\d+$/.test(this.packageIdSignal()));
    isCorrectLength = computed(() => this.packageIdSignal().length === 23);

    isInvalid = computed(() => !this.hasDigitsOnly() || !this.isCorrectLength())
}
