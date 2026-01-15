import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { BorrowingDTO } from 'app/borrowing/borrowing.model';
import { map } from 'rxjs';
import { transformRecordToMap } from 'app/common/utils';


@Injectable({
  providedIn: 'root',
})
export class BorrowingService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/borrowings';

  getAllBorrowings() {
    return this.http.get<BorrowingDTO[]>(this.resourcePath);
  }

  getBorrowing(borrowingId: number) {
    return this.http.get<BorrowingDTO>(this.resourcePath + '/' + borrowingId);
  }

  createBorrowing(borrowingDTO: BorrowingDTO) {
    return this.http.post<number>(this.resourcePath, borrowingDTO);
  }

  updateBorrowing(borrowingId: number, borrowingDTO: BorrowingDTO) {
    return this.http.put<number>(this.resourcePath + '/' + borrowingId, borrowingDTO);
  }

  deleteBorrowing(borrowingId: number) {
    return this.http.delete(this.resourcePath + '/' + borrowingId);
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
