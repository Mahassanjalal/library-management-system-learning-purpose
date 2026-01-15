export class StaffDTO {

  constructor(data:Partial<StaffDTO>) {
    Object.assign(this, data);
  }

  staffId?: number|null;
  role?: string|null;
  employmentDate?: string|null;
  user?: number|null;

}
