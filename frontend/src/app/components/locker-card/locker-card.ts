import {Component, EventEmitter, Input, Output} from '@angular/core';
import {Locker} from '../../model/locker';

@Component({
  selector: 'app-locker-card',
  imports: [],
  templateUrl: './locker-card.html',
  styleUrl: './locker-card.css',
})
export class LockerCard {
    @Input() locker!:Locker
    @Output() onSelect = new EventEmitter<any>();

    selectThisLocker() {
        this.onSelect.emit(this.locker);
    }

    isActive() {
        return this.locker.status === "ACTIVE";
    }

    getTextStatus():string {
        let statusText = ''
        switch (this.locker.status) {
            case "ACTIVE": statusText = "Aktywny"; break;
            case "MAINTENANCE": statusText = "Przerwa techniczna"; break;
            case "OFFLINE": statusText = "Wyłączony"; break;
        }

        return statusText
    }
}
