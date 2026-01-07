import {Component, Input, OnInit} from '@angular/core';
import {ActivatedRoute} from '@angular/router';
import {PackageInfoCard} from '../../components/package-info-card/package-info-card';

@Component({
  selector: 'app-package-info-page',
    imports: [
        PackageInfoCard
    ],
  templateUrl: './package-info-page.html',
  styleUrl: './package-info-page.css',
})
export class PackageInfoPage implements OnInit{
    @Input() packageId!: String;

    constructor(private route: ActivatedRoute) {
    }

    ngOnInit(): void {
        this.route.paramMap.subscribe(params => {
            this.packageId = params.get('packageId')!;
        })
    }
}
