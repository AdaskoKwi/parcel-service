import {Component, computed, model} from '@angular/core';
import {RouterLink} from '@angular/router';
import {FormsModule} from '@angular/forms';

@Component({
  selector: 'app-track-package-page',
    imports: [
        RouterLink,
        FormsModule
    ],
  templateUrl: './track-package-page.html',
  styleUrl: './track-package-page.css',
})
export class TrackPackagePage {
    packageId = model<string>("")

    hasDigitsOnly = computed(() => /^\d+$/.test(this.packageId()));
    isCorrectLength = computed(() => this.packageId().length === 23);

    isInvalid = computed(() => !this.hasDigitsOnly() || !this.isCorrectLength())
}
