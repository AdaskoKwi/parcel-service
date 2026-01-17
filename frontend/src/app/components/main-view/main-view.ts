import { Component } from '@angular/core';
import {NavigationCard} from '../navigation-card/navigation-card';
import {RouterLink} from '@angular/router';

@Component({
  selector: 'app-main-view',
    imports: [
        NavigationCard,
        RouterLink
    ],
  templateUrl: './main-view.html',
  styleUrl: './main-view.css',
})
export class MainView {

}
