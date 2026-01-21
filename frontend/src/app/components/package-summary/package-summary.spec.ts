import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PackageSummary } from './package-summary';

describe('PackageSummary', () => {
  let component: PackageSummary;
  let fixture: ComponentFixture<PackageSummary>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PackageSummary]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PackageSummary);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
