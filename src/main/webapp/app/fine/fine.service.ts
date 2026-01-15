import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { FineDTO } from 'app/fine/fine.model';
import { map } from 'rxjs';
import { transformRecordToMap } from 'app/common/utils';


@Injectable({
  providedIn: 'root',
})
export class FineService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/fines';

  getAllFines() {
    return this.http.get<FineDTO[]>(this.resourcePath);
  }

  getFine(fineId: number) {
    return this.http.get<FineDTO>(this.resourcePath + '/' + fineId);
  }

  createFine(fineDTO: FineDTO) {
    return this.http.post<number>(this.resourcePath, fineDTO);
  }

  updateFine(fineId: number, fineDTO: FineDTO) {
    return this.http.put<number>(this.resourcePath + '/' + fineId, fineDTO);
  }

  deleteFine(fineId: number) {
    return this.http.delete(this.resourcePath + '/' + fineId);
  }

  getUserValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/userValues')
        .pipe(map(transformRecordToMap));
  }

  getBorrowingValues() {
    return this.http.get<Record<string, number>>(this.resourcePath + '/borrowingValues')
        .pipe(map(transformRecordToMap));
  }

}
