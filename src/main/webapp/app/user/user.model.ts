export class UserDTO {

  constructor(data:Partial<UserDTO>) {
    Object.assign(this, data);
  }

  userId?: number|null;
  firstName?: string|null;
  lastName?: string|null;
  email?: string|null;
  password?: string|null;
  phoneNumber?: string|null;
  address?: string|null;
  userType?: string|null;
  membershipDate?: string|null;
  externalId?: string|null;
  loginType?: string|null;
  resetUid?: string|null;
  resetUidStart?: string|null;

}
