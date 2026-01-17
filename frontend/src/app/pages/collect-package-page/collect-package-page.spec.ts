import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CollectPackagePage } from './collect-package-page';

describe('CollectPackagePage', () => {
  let component: CollectPackagePage;
  let fixture: ComponentFixture<CollectPackagePage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CollectPackagePage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CollectPackagePage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
