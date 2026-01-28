import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RedirectPackagePage } from './redirect-package-page';

describe('RedirectPackagePage', () => {
  let component: RedirectPackagePage;
  let fixture: ComponentFixture<RedirectPackagePage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RedirectPackagePage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RedirectPackagePage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
