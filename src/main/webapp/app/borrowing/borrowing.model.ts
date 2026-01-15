export class BorrowingDTO {

  constructor(data:Partial<BorrowingDTO>) {
    Object.assign(this, data);
  }

  borrowingId?: number|null;
  borrowDate?: string|null;
  dueDate?: string|null;
  returnDate?: string|null;
  status?: string|null;
  user?: number|null;
  book?: number|null;

}
