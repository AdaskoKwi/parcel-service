import {Component, computed, model} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {RouterLink} from '@angular/router';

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
    packageId = model<string>("")

    hasDigitsOnly = computed(() => /^\d+$/.test(this.packageId()));
    isCorrectLength = computed(() => this.packageId().length === 23);

    isInvalid = computed(() => !this.hasDigitsOnly() || !this.isCorrectLength())
}
