import {Component, inject, input, OnInit, signal} from '@angular/core';
import {Parcel} from '../../model/parcel';
import {ParcelService} from '../../services/parcel/parcel-service';
import {ParcelSize} from '../../model/union-types/ParcelSize';
import {RouterLink} from '@angular/router';

@Component({
  selector: 'app-package-info-card',
    imports: [
        RouterLink
    ],
  templateUrl: './package-info-card.html',
  styleUrl: './package-info-card.css',
})
export class PackageInfoCard implements OnInit{
    private parcelService = inject(ParcelService);

    statusText: string = "";
    sizeText: string = "";

    parcelId = input.required<string | null>();
    parcel= signal<Parcel | null>(null);

    ngOnInit(): void {
        this.loadParcel(this.parcelId()!);
        console.log(this.parcel())
    }

    loadParcel(id: string) {
        this.parcelService.getById(id).subscribe(parcel => {
                this.parcel.set(parcel);
                console.log(`ID ${id}`);
            }
        );
    }

    isShipped() {
         return this.parcel()?.status === "SHIPPED";
    }

    isCollected() {
        return this.parcel()?.status === "COLLECTED";
    }

    getStatusText() {
         switch (this.parcel()?.status) {
             case "PENDING": this.statusText = "Oczekujący"; break;
             case "IN_TRANSIT": this.statusText = "W drodze"; break;
             case "SHIPPED": this.statusText = "W paczkomacie"; break;
             case  "COLLECTED": this.statusText = "Odebrano"; break;
         }

         return this.statusText;
    }

    isFragile() {
        return this.parcel()?.isFragile ? "Tak" : "Nie";
    }

    getSizeText(size: ParcelSize | undefined) {
         switch (size) {
             case "SMALL": this.sizeText = "Mała"; break;
             case "MEDIUM": this.sizeText = "Średnia"; break;
             case "LARGE": this.sizeText = "Duża"; break;
         }
         return this.sizeText;
    }
}
