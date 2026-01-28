import {inject, Injectable} from '@angular/core';
import {HttpClient, HttpErrorResponse} from '@angular/common/http';
import {catchError, Observable, throwError} from 'rxjs';
import {Locker} from '../../model/locker';

@Injectable({
  providedIn: 'root',
})
export class LockerService {
    private http = inject(HttpClient);
    private readonly LOCKER_API_URL = 'http://localhost:8080/lockers';

    getAll(): Observable<Locker[]> {
        const url = `${this.LOCKER_API_URL}/`

        return this.http.get<Locker[]>(url).pipe(
            catchError(this.handleError)
        );
    }

    addParcelToLocker(lockerId: number, parcelId: string): Observable<void> {
        const url = `${this.LOCKER_API_URL}/add/${lockerId}`;

        return this.http.put<void>(url, { parcelId: parcelId}).pipe(
            catchError(this.handleError)
        );
    }

    removeParcelFromLocker(parcelId: string): Observable<void> {
        const url = `${this.LOCKER_API_URL}/remove/${parcelId}`;

        return this.http.put<void>(url, {id: parcelId}).pipe(
            catchError(this.handleError)
        );
    }

    redirectParcel(newLockerId: number, parcelId: string) {
        const url = `${this.LOCKER_API_URL}/redirect`;

        return this.http.put<void>(url, {
            lockerId: newLockerId,
            parcelId: parcelId
        }).pipe(
            catchError(this.handleError)
        );
    }

    getByParcelId(parcelId: string) {
        const url = `${this.LOCKER_API_URL}/by-parcel/${parcelId}`;

        return this.http.get<Locker>(url).pipe(
            catchError(this.handleError)
        );
    }

    private handleError(error: HttpErrorResponse) {
        let errorMessage = 'Unknown error occurred';

        console.error(error);
        return throwError(() => new Error(errorMessage));
    }
}
