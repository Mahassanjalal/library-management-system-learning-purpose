export class ReservationDTO {

  constructor(data:Partial<ReservationDTO>) {
    Object.assign(this, data);
  }

  reservationId?: number|null;
  reservationDate?: string|null;
  status?: string|null;
  user?: number|null;
  book?: number|null;

}
