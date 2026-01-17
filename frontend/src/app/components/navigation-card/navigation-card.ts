import {Component, Input} from '@angular/core';

@Component({
  selector: 'app-navigation-card',
    imports: [],
  templateUrl: './navigation-card.html',
  styleUrl: './navigation-card.css',
})
export class NavigationCard {
    @Input() navigationAction!: String
}
