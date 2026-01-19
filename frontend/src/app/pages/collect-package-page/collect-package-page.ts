import {Component, computed, inject, model, signal} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {Router, RouterLink} from '@angular/router';
import {ParcelService} from '../../services/parcel/parcel-service';
import {Parcel} from '../../model/parcel';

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
    private router = inject(Router);

    handleParcelCollection() {
        this.loadParcel(this.parcelId());

        let status = this.parcel()?.status;
        let id = this.parcel()?.id;

        if (status === "SHIPPED") {
            this.parcelService.updateStatus(id, "COLLECTED");
            console.log(`Collected package of id ${id}`);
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
