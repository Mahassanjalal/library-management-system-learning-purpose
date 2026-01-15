export class AuthenticationRequest {

  constructor(data:Partial<AuthenticationRequest>) {
    Object.assign(this, data);
  }

  email?: string|null;
  password?: string|null;
  rememberMe?: boolean|null;

}

export class AuthenticationResponse {
  accessToken?: string;
  refreshToken?: string;
}

export class RegistrationRequest {

  constructor(data:Partial<RegistrationRequest>) {
    Object.assign(this, data);
  }

  firstName?: string|null;
  lastName?: string|null;
  email?: string|null;
  password?: string|null;
  phoneNumber?: string|null;
  address?: string|null;
  userType?: string|null;
  membershipDate?: string|null;

}
