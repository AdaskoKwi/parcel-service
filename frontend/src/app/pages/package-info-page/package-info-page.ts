import {Component, inject, OnInit} from '@angular/core';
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
    packageId: String | null = null;
    private route = inject(ActivatedRoute)

    ngOnInit(): void {
        this.packageId = this.route.snapshot.paramMap.get('packageId');
    }
}
