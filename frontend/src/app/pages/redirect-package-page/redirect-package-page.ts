import {Component, inject, model, OnInit, signal} from '@angular/core';
import {ActivatedRoute, Router} from '@angular/router';
import {LockerService} from '../../services/locker/locker-service';
import {Locker} from '../../model/locker';
import {LockerCard} from '../../components/locker-card/locker-card';

@Component({
  selector: 'app-redirect-package-page',
    imports: [
        LockerCard
    ],
  templateUrl: './redirect-package-page.html',
  styleUrl: './redirect-package-page.css',
})
export class RedirectPackagePage implements OnInit {
    private activatedRoute = inject(ActivatedRoute);
    private lockerService = inject(LockerService);
    private router = inject(Router);

    parcelId = this.activatedRoute.snapshot.paramMap.get('parcelId');
    isLockerSelected: boolean = false;

    currentLocker = model<Locker | undefined>(undefined);
    lockers = signal<Locker[]>([]);

    ngOnInit(): void {
        this.loadAllLockers();
    }

    private loadAllLockers() {
        this.lockerService.getAll().subscribe(lockers => {
            this.lockers.set(lockers);
            console.log(this.lockers)
        });
    }

    handleLockerSelection(selectedLocker: Locker) {
        this.currentLocker.set(selectedLocker);
        this.isLockerSelected = !this.isLockerSelected;
    }

     handleRedirectionAndRouteToTracker() {
        const newLockerId = this.currentLocker()?.id;

        this.lockerService.redirectParcel(newLockerId!, this.parcelId!).subscribe(() => {
            this.router.navigate(['/track', this.parcelId]);

            this.currentLocker.set(undefined);
            this.lockers.set([]);
            this.parcelId = '';
        });
    }
}
