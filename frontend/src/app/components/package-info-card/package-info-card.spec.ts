import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PackageInfoCard } from './package-info-card';

describe('PackageInfoCard', () => {
  let component: PackageInfoCard;
  let fixture: ComponentFixture<PackageInfoCard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PackageInfoCard]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PackageInfoCard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
