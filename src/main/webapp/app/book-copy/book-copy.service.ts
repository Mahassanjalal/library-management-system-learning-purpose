import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { BookCopyDTO } from 'app/book-copy/book-copy.model';
import { map } from 'rxjs';
import { transformRecordToMap } from 'app/common/utils';


@Injectable({
  providedIn: 'root',
})
export class BookCopyService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/bookCopies';

  getAllBookCopies() {
    return this.http.get<BookCopyDTO[]>(this.resourcePath);
  }

  getBookCopy(copyId: number) {
    return this.http.get<BookCopyDTO>(this.resourcePath + '/' + copyId);
  }

  createBookCopy(bookCopyDTO: BookCopyDTO) {
    return this.http.post<number>(this.resourcePath, bookCopyDTO);
  }

  updateBookCopy(copyId: number, bookCopyDTO: BookCopyDTO) {
    return this.http.put<number>(this.resourcePath + '/' + copyId, bookCopyDTO);
  }

  deleteBookCopy(copyId: number) {
    return this.http.delete(this.resourcePath + '/' + copyId);
  }

  getBookValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/bookValues')
        .pipe(map(transformRecordToMap));
  }

  getBranchValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/branchValues')
        .pipe(map(transformRecordToMap));
  }

}
