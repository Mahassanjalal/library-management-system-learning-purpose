export class BranchDTO {

  constructor(data:Partial<BranchDTO>) {
    Object.assign(this, data);
  }

  branchId?: number|null;
  branchName?: string|null;
  address?: string|null;
  phoneNumber?: string|null;
  email?: string|null;

}
