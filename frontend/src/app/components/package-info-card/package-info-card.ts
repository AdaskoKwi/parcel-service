import { Component } from '@angular/core';

@Component({
  selector: 'app-package-info-card',
  imports: [],
  templateUrl: './package-info-card.html',
  styleUrl: './package-info-card.css',
})
export class PackageInfoCard {
     testPackage = {
        fragile: true,
        id: "20251228140409750468669",
        receiver: "Adam Nowakowski",
        sender: "Adam Nowak",
        size: "SMALL",
        status: "PENDING"
    }
}
