import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { ReservationDTO } from 'app/reservation/reservation.model';
import { map } from 'rxjs';
import { transformRecordToMap } from 'app/common/utils';


@Injectable({
  providedIn: 'root',
})
export class ReservationService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/reservations';

  getAllReservations() {
    return this.http.get<ReservationDTO[]>(this.resourcePath);
  }

  getReservation(reservationId: number) {
    return this.http.get<ReservationDTO>(this.resourcePath + '/' + reservationId);
  }

  createReservation(reservationDTO: ReservationDTO) {
    return this.http.post<number>(this.resourcePath, reservationDTO);
  }

  updateReservation(reservationId: number, reservationDTO: ReservationDTO) {
    return this.http.put<number>(this.resourcePath + '/' + reservationId, reservationDTO);
  }

  deleteReservation(reservationId: number) {
    return this.http.delete(this.resourcePath + '/' + reservationId);
  }

  getUserValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/userValues')
        .pipe(map(transformRecordToMap));
  }

  getBookValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/bookValues')
        .pipe(map(transformRecordToMap));
  }

}
