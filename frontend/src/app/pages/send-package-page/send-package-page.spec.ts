import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SendPackagePage } from './send-package-page';

describe('SendPackagePage', () => {
  let component: SendPackagePage;
  let fixture: ComponentFixture<SendPackagePage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SendPackagePage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SendPackagePage);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
