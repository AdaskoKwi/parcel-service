import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PackageInfoPage } from './package-info-page';

describe('PackageInfoPage', () => {
  let component: PackageInfoPage;
  let fixture: ComponentFixture<PackageInfoPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PackageInfoPage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PackageInfoPage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
