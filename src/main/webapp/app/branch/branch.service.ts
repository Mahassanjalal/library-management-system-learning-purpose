import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { BranchDTO } from 'app/branch/branch.model';


@Injectable({
  providedIn: 'root',
})
export class BranchService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/branches';

  getAllBranches() {
    return this.http.get<BranchDTO[]>(this.resourcePath);
  }

  getBranch(branchId: number) {
    return this.http.get<BranchDTO>(this.resourcePath + '/' + branchId);
  }

  createBranch(branchDTO: BranchDTO) {
    return this.http.post<number>(this.resourcePath, branchDTO);
  }

  updateBranch(branchId: number, branchDTO: BranchDTO) {
    return this.http.put<number>(this.resourcePath + '/' + branchId, branchDTO);
  }

  deleteBranch(branchId: number) {
    return this.http.delete(this.resourcePath + '/' + branchId);
  }

}
