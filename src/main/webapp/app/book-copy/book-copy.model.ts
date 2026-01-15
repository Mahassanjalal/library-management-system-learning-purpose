export class BookCopyDTO {

  constructor(data:Partial<BookCopyDTO>) {
    Object.assign(this, data);
  }

  copyId?: number|null;
  status?: string|null;
  book?: number|null;
  branch?: number|null;

}
