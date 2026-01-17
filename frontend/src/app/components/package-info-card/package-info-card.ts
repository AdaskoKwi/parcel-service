import {Component, Input} from '@angular/core';
import {Package} from '../../model/package';
import {User} from '../../model/user';

@Component({
  selector: 'app-package-info-card',
    imports: [
    ],
  templateUrl: './package-info-card.html',
  styleUrl: './package-info-card.css',
})
export class PackageInfoCard {
    statusText: string = "";
    sizeText: string = "";
    @Input() packageId: string = "";

     testPackage: Package = {
        isFragile: true,
        id: "20251228140409750468669",
        receiver: {
            firstName: "Adam",
            lastName: "Nowakowski"
        },
        sender: {
            firstName: "Adam",
            lastName: "Nowak"
        },
        size: "SMALL",
        status: "SHIPPED",
         selectedLocker: null
    }

    isShipped() {
         return this.testPackage.status === "SHIPPED";
    }

    isCollected() {
        return this.testPackage.status === "COLLECTED";
    }

    getStatusText() {
         switch (this.testPackage.status) {
             case "PENDING": this.statusText = "Oczekujący"; break;
             case "IN_TRANSIT": this.statusText = "W drodze"; break;
             case "SHIPPED": this.statusText = "Dostarczona"; break;
         }

         return this.statusText;
    }

    isFragile() {
        return this.testPackage.isFragile ? "Tak" : "Nie";
    }

    getUserData(user: User) {
         return user.firstName + " " + user.lastName;
    }

    getSizeText(size: string) {
         switch (size) {
             case "SMALL": this.sizeText = "Mała"; break;
             case "MEDIUM": this.sizeText = "Średnia"; break;
             case "LARGE": this.sizeText = "Duża"; break;
         }
         return this.sizeText;
    }
}
