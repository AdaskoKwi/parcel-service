import {inject, Injectable} from '@angular/core';
import {HttpClient, HttpErrorResponse} from '@angular/common/http';
import {Parcel} from '../../model/parcel';
import {catchError, Observable, throwError} from 'rxjs';
import {ParcelStatus} from '../../model/union-types/ParcelStatus';

@Injectable({
  providedIn: 'root',
})
export class ParcelService {
    private http = inject(HttpClient);
    private readonly PARCEL_API_URL = 'http://localhost:8080/parcels';

    getById(id: string) {
        const url = `${this.PARCEL_API_URL}/${id}`;

        return this.http.get<Parcel>(url).pipe(
            catchError(this.handleError)
        );
    }

    addParcel(parcel: Parcel): Observable<string> {
        const url = `${this.PARCEL_API_URL}/add`;

        return this.http.post(url, parcel, {responseType: "text"}).pipe(
            catchError(this.handleError)
        );
    }

    updateStatus(id: string | undefined, status: ParcelStatus): Observable<void> {
        const url = `${this.PARCEL_API_URL}/status/${id}`;

        return this.http.put<void>(url, {status: status}).pipe(
            catchError(this.handleError)
        );
    }

    private handleError(error: HttpErrorResponse) {
        let errorMessage = 'Unknown error occurred';

        if (error.status === 404) {
            errorMessage = "No parcel of given id found";
        }

        console.error(error);
        return throwError(() => new Error(errorMessage));
    }
}
