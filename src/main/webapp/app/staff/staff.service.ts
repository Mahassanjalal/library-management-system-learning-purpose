import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { StaffDTO } from 'app/staff/staff.model';
import { map } from 'rxjs';
import { transformRecordToMap } from 'app/common/utils';


@Injectable({
  providedIn: 'root',
})
export class StaffService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/staffs';

  getAllStaffs() {
    return this.http.get<StaffDTO[]>(this.resourcePath);
  }

  getStaff(staffId: number) {
    return this.http.get<StaffDTO>(this.resourcePath + '/' + staffId);
  }

  createStaff(staffDTO: StaffDTO) {
    return this.http.post<number>(this.resourcePath, staffDTO);
  }

  updateStaff(staffId: number, staffDTO: StaffDTO) {
    return this.http.put<number>(this.resourcePath + '/' + staffId, staffDTO);
  }

  deleteStaff(staffId: number) {
    return this.http.delete(this.resourcePath + '/' + staffId);
  }

  getUserValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/userValues')
        .pipe(map(transformRecordToMap));
  }

}
