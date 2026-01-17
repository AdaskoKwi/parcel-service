import {Component, inject, OnInit} from '@angular/core';
import {LockerCard} from '../../components/locker-card/locker-card';
import {FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators} from '@angular/forms';
import {InfoContainer} from '../../components/info-container/info-container';
import {Locker} from '../../model/locker';

@Component({
  selector: 'app-send-package-page',
    imports: [
        LockerCard,
        FormsModule,
        InfoContainer,
        ReactiveFormsModule
    ],
  templateUrl: './send-package-page.html',
  styleUrl: './send-package-page.css',
})
export class SendPackagePage implements OnInit{
    private formBuilder: FormBuilder = inject(FormBuilder)
    isLockerSelected: boolean = false;
    packageForm!: FormGroup;
    sizes: string[] = ["Mała", "Średnia", "Duża"];

    ngOnInit(): void {
        this.packageForm = this.formBuilder.group({
            size: ["Mała", Validators.required],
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

    handleLockerSelection(selectedLocker: any) {
        this.packageForm.get('selectedLocker')?.setValue(selectedLocker);
        this.isLockerSelected = !this.isLockerSelected;
    }

    handleLockerChange() {
        this.packageForm.get('selectedLocker')?.setValue(null);
        this.isLockerSelected = !this.isLockerSelected;
    }

    onSubmit() {
        if (this.packageForm.valid) {
            console.log("Dane wysyłki: ", this.packageForm.value);
        }
    }

    isFragile() {
        return this.packageForm.value.isFragile ? "Tak" : "Nie";
    }

    lockers: Locker[] = [
        {
            id: 5,
            status: "ACTIVE",
            location: "ul. Lipowa 13, 20-120 Lublin",
            parcels: [],
            slots: [
                {
                    id: 105,
                    size: "SMALL",
                    capacity: 20
                },
                {
                    id: 106,
                    size: "MEDIUM",
                    capacity: 10
                },
                {
                    id: 107,
                    size: "LARGE",
                    capacity: 5
                }
            ]
        },
        {
            id: 6,
            status: "ACTIVE",
            location: "ul. Lipowa 13, 20-120 Lublin",
            parcels: [],
            slots: [
                {
                    id: 105,
                    size: "SMALL",
                    capacity: 20
                },
                {
                    id: 106,
                    size: "MEDIUM",
                    capacity: 10
                },
                {
                    id: 107,
                    size: "LARGE",
                    capacity: 5
                }
            ]
        }
    ]
}
