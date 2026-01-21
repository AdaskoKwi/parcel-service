import {Component, input, model} from '@angular/core';

@Component({
  selector: 'app-alert-popup',
  imports: [],
  templateUrl: './alert-popup.html',
  styleUrl: './alert-popup.css',
})
export class AlertPopup {
    isOpen = model(false);
    title = input('Informacja');
    message = input('');
}
