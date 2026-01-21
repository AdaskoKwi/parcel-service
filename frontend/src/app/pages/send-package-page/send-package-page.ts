import {Component, inject, OnInit, signal} from '@angular/core';
import {LockerCard} from '../../components/locker-card/locker-card';
import {FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators} from '@angular/forms';
import {InfoContainer} from '../../components/info-container/info-container';
import {Locker} from '../../model/locker';
import {LockerService} from '../../services/locker/locker-service';
import {ParcelService} from '../../services/parcel/parcel-service';
import {Parcel} from '../../model/parcel';
import {Router} from '@angular/router';
import {ParcelSize} from '../../model/union-types/ParcelSize';
import {PackageSummary} from '../../components/package-summary/package-summary';

@Component({
  selector: 'app-send-package-page',
    imports: [
        LockerCard,
        FormsModule,
        InfoContainer,
        ReactiveFormsModule,
        PackageSummary,
    ],
  templateUrl: './send-package-page.html',
  styleUrl: './send-package-page.css',
})
export class SendPackagePage implements OnInit{
    private router = inject(Router)
    private formBuilder: FormBuilder = inject(FormBuilder);
    private lockerService: LockerService = inject(LockerService);
    private parcelService: ParcelService = inject(ParcelService);

    lockers = signal<Locker[]>([]);

    isLockerSelected: boolean = false;
    parcelForm!: FormGroup;
    sizes: ParcelSize[] = ["SMALL", "MEDIUM", "LARGE"];

    ngOnInit(): void {
        this.loadAllLockers();

        this.parcelForm = this.formBuilder.group({
            size: ["SMALL", Validators.required],
            sender: this.formBuilder.group({
                firstName: ["", Validators.required],
                lastName: ["", Validators.required]
            }),
            receiver: this.formBuilder.group({
                firstName: ["", Validators.required],
                lastName: ["", Validators.required]
            }),
            isFragile: [false, Validators.required],
            selectedLocker: [null, Validators.required]
        })
    };

    private loadAllLockers() {
        this.lockerService.getAll().subscribe(lockers => {
            this.lockers.set(lockers);
            console.log(this.lockers)
        });
    }

    handleLockerSelection(selectedLocker: any) {
        this.parcelForm.get('selectedLocker')?.setValue(selectedLocker);
        this.isLockerSelected = !this.isLockerSelected;
    }

    handleLockerChange() {
        this.parcelForm.get('selectedLocker')?.setValue(null);
        this.isLockerSelected = !this.isLockerSelected;
    }

    onSubmit() {
        if (this.parcelForm.valid) {
            const val = this.parcelForm.getRawValue();

            const locker: Locker = val.selectedLocker;

            const parcel: Parcel = {
                id: '',
                size: val.size,
                sender: `${val.sender.firstName} ${val.sender.lastName}`,
                receiver: `${val.receiver.firstName} ${val.receiver.lastName}`,
                isFragile: val.isFragile,
                status: "PENDING"
            };

            this.parcelService.addParcel(parcel).subscribe({
                    next: (parcelId) => {
                        console.log(parcelId);

                        this.lockerService.addParcelToLocker(locker.id, parcelId).subscribe(() => {
                            this.router.navigate(['/track', parcelId!]);
                            parcelId = '';
                        });
                    }
                }
            );

        }
    }

    isFragile() {
        return this.parcelForm.value.isFragile ? "Tak" : "Nie";
    }

    getSizeText(size: ParcelSize) {
        switch (size) {
            case "SMALL": return "Mała";
            case "MEDIUM": return "Średnia";
            case "LARGE": return "Duża";
        }
    }
}
