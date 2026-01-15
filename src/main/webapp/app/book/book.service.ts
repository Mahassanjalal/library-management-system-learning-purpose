import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { BookDTO } from 'app/book/book.model';
import { map } from 'rxjs';
import { transformRecordToMap } from 'app/common/utils';


@Injectable({
  providedIn: 'root',
})
export class BookService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/books';

  getAllBooks() {
    return this.http.get<BookDTO[]>(this.resourcePath);
  }

  getBook(bookId: number) {
    return this.http.get<BookDTO>(this.resourcePath + '/' + bookId);
  }

  createBook(bookDTO: BookDTO) {
    return this.http.post<number>(this.resourcePath, bookDTO);
  }

  updateBook(bookId: number, bookDTO: BookDTO) {
    return this.http.put<number>(this.resourcePath + '/' + bookId, bookDTO);
  }

  deleteBook(bookId: number) {
    return this.http.delete(this.resourcePath + '/' + bookId);
  }

  getCategoryValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/categoryValues')
        .pipe(map(transformRecordToMap));
  }

  getBookAuthorAuthorsValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/bookAuthorAuthorsValues')
        .pipe(map(transformRecordToMap));
  }

  getBookCategoryCategoriesValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/bookCategoryCategoriesValues')
        .pipe(map(transformRecordToMap));
  }

}
