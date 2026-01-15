export class FineDTO {

  constructor(data:Partial<FineDTO>) {
    Object.assign(this, data);
  }

  fineId?: number|null;
  fineAmount?: string|null;
  fineDate?: string|null;
  paymentStatus?: string|null;
  user?: number|null;
  borrowing?: number|null;

}
