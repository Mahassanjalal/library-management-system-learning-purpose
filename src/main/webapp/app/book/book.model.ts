export class BookDTO {

  constructor(data:Partial<BookDTO>) {
    Object.assign(this, data);
  }

  bookId?: number|null;
  title?: string|null;
  isbn?: string|null;
  author?: string|null;
  publisher?: string|null;
  yearOfPublication?: number|null;
  numberOfCopies?: number|null;
  availableCopies?: number|null;
  edition?: string|null;
  language?: string|null;
  description?: string|null;
  category?: number|null;
  bookAuthorAuthors?: number[]|null;
  bookCategoryCategories?: number[]|null;

}
