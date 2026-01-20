import {Component, computed, inject, model, signal} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {Router, RouterLink} from '@angular/router';
import {ParcelService} from '../../services/parcel/parcel-service';
import {Parcel} from '../../model/parcel';
import {LockerService} from '../../services/locker/locker-service';

@Component({
  selector: 'app-collect-package-page',
    imports: [
        RouterLink,
        FormsModule
    ],
  templateUrl: './collect-package-page.html',
  styleUrl: './collect-package-page.css',
})
export class CollectPackagePage {
    private parcelService = inject(ParcelService);
    private lockerService = inject(LockerService);
    private router = inject(Router);

    handleParcelCollection() {
        let id = this.parcelId();
        this.loadParcel(id);

        let status = this.parcel()?.status;

        console.log(this.parcel());

        if (status === "SHIPPED") {
            this.parcelService.updateStatus(id, "COLLECTED").subscribe();
            this.lockerService.removeParcelFromLocker(id).subscribe();
            alert(`Odebrano paczkę o id ${id}`);
        } else {
            alert("Paczka musi być dostarczona by można było ją odebrać")
            this.router.navigate(['/collect'])
        }
    }

    loadParcel(id: string) {
        this.parcelService.getById(id).subscribe(parcel => {
                this.parcel.set(parcel);
                console.log(`ID ${id}`);
            }
        );
    }

    parcel = signal<Parcel | null>(null);

    parcelId = model<string>("")

    hasDigitsOnly = computed(() => /^\d+$/.test(this.parcelId()));
    isCorrectLength = computed(() => this.parcelId().length === 23);

    isInvalid = computed(() => !this.hasDigitsOnly() || !this.isCorrectLength())
}
