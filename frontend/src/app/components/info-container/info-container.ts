import {Component, Input} from '@angular/core';
import {ReactiveFormsModule} from '@angular/forms';

@Component({
  selector: 'app-info-container',
    imports: [
        ReactiveFormsModule
    ],
  templateUrl: './info-container.html',
  styleUrl: './info-container.css',
})
export class InfoContainer {
    @Input() label!: string
    @Input() group!: any
}
