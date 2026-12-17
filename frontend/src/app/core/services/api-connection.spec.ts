import { TestBed } from '@angular/core/testing';
import { ApiConnection } from './api-connection';

describe('ApiConnection', () => {
  let service: ApiConnection;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ApiConnection);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
