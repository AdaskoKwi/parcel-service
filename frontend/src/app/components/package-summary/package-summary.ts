import {Component, input} from '@angular/core';

@Component({
  selector: 'app-package-summary',
  imports: [],
  templateUrl: './package-summary.html',
  styleUrl: './package-summary.css',
})
export class PackageSummary {
    size = input();
    senderName = input('');
    senderLastName = input('');
    receiverName = input('');
    receiverLastName = input('');
    isFragileText = input('');
    locker = input();
}
