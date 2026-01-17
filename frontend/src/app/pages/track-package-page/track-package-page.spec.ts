import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TrackPackagePage } from './track-package-page';

describe('TrackPackagePage', () => {
  let component: TrackPackagePage;
  let fixture: ComponentFixture<TrackPackagePage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TrackPackagePage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TrackPackagePage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
