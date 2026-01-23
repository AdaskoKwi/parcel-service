import {Component, inject, input, OnInit, signal} from '@angular/core';
import {Parcel} from '../../model/parcel';
import {ParcelService} from '../../services/parcel/parcel-service';
import {ParcelSize} from '../../model/union-types/ParcelSize';
import {RouterLink} from '@angular/router';
import {Locker} from '../../model/locker';
import {LockerService} from '../../services/locker/locker-service';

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
    private lockerService = inject(LockerService);

    statusText: string = "";
    sizeText: string = "";

    parcelId = input.required<string | null>();
    parcel= signal<Parcel | null>(null);
    locker = signal<Locker | undefined>(undefined)

    ngOnInit(): void {
        this.loadParcel(this.parcelId()!);
        this.loadLockerContainingParcel(this.parcelId()!);

        console.log(this.parcel());
        console.log(this.locker());
    }

    loadParcel(id: string) {
        this.parcelService.getById(id).subscribe(parcel => {
            this.parcel.set(parcel);
            console.log(`ID ${id}`);
        });
    }

    loadLockerContainingParcel(id: string) {
        this.lockerService.getByParcelId(id).subscribe(locker => {
            this.locker.set(locker);
            console.log(`Locked ID: ${locker.id}`)
        });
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
