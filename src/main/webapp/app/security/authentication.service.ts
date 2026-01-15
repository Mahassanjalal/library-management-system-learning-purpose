import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { tap } from 'rxjs';
import { environment } from 'environments/environment';
import { AuthenticationRequest, AuthenticationResponse, RegistrationRequest } from 'app/security/authentication.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';


export const USER = 'USER';
export const ADMIN = 'ADMIN';

@Injectable({
  providedIn: 'root',
})
export class AuthenticationService {

  http = inject(HttpClient);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);
  loginPath = environment.apiPath + '/authenticate';
  loginPathGoogle = environment.apiPath + '/authenticateGoogle';
  loginPathFacebook = environment.apiPath + '/authenticateFacebook';
  refreshPath = environment.apiPath + '/refresh';
  registerPath = environment.apiPath + '/register';

  loginSuccessUrl: string = '/';
  updateIntervalSeconds: number = 15;
  randomState: string|null = null;
  popup: Window|null = null;

  init() {
    // check refresh token on application start and every x seconds
    this.updateRefreshToken();
    setInterval(() => this.updateRefreshToken(), this.updateIntervalSeconds * 1000);
    // check for completion of oauth process
    setInterval(() => this.checkPopup(), 500);
  }

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      loginRequired: $localize`:@@authentication.login.required:Please login to access this area.`,
      missingRole: $localize`:@@authentication.role.missing:You do not have sufficient rights to access this area.`,
      logoutSuccess: $localize`:@@authentication.logout.success:Your logout was successful.`
    };
    return messages[key];
  }

  checkAccessAllowed(route: ActivatedRouteSnapshot) {
    const roles = route.data['roles'];
    const targetUrl = this.router.getCurrentNavigation()?.finalUrl?.toString();
    if (targetUrl && !this.isLoggedIn() && ['/login', '/register', '/passwordReset/start', '/error'].indexOf(targetUrl) === -1) {
      this.loginSuccessUrl = targetUrl;
    }
    if (roles && !this.isLoggedIn()) {
      // show login page
      this.router.navigate(['/login'], {
            state: {
              msgInfo: this.getMessage('loginRequired')
            }
          });
      return false;
    } else if (roles && !this.hasAnyRole(roles)) {
      // show error page with message
      this.router.navigate(['/error'], {
            state: {
              errorStatus: '403',
              msgError: this.getMessage('missingRole')
            }
          });
      return false;
    }
    return true;
  }

  getLoginSuccessUrl() {
    return this.loginSuccessUrl;
  }

  login(authenticationRequest: AuthenticationRequest) {
    return this.http.post<AuthenticationResponse>(this.loginPath, authenticationRequest)
        .pipe(tap((data) => this.setSession(data)));
  }

  getRandomString() {
    const charset = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
    const randomValues = new Uint8Array(12);
    crypto.getRandomValues(randomValues);
    return Array.from(randomValues)
        .map((x) => charset[x % charset.length])
        .join('');
  }

  startLogin(providerId: string, targetUrl: string) {
    const width = 600;
    const height = 450;
    const left = (window.screen.width / 2) - (width / 2);
    const top = (window.screen.height / 2) - (height / 2);
    const redirectUrl = `${window.location.origin}/completeLogin?provider=${providerId}`;
    this.randomState = this.getRandomString();
    this.popup = window.open(
          `${targetUrl}&redirect_uri=${redirectUrl}&state=${this.randomState}`,
          'login',
          `width=${width},height=${height},left=${left},top=${top}`
        );
  }

  loginGoogle() {
    this.startLogin('google', `https://accounts.google.com/o/oauth2/v2/auth?client_id=${environment.googleClientId}&response_type=code&scope=profile`);
  }

  loginFacebook() {
    this.startLogin('facebook', `https://www.facebook.com/v22.0/dialog/oauth?client_id=${environment.facebookClientId}`);
  }

  completeLogin(providerId: string, code: string) {
    let authPath;
    if (providerId === 'google') {
      authPath = this.loginPathGoogle;
    }
    if (providerId === 'facebook') {
      authPath = this.loginPathFacebook;
    }
    this.http.post<AuthenticationResponse>(authPath!, { code })
        .subscribe({
          next: (data) => {
            this.setSession(data);
            this.router.navigate([this.getLoginSuccessUrl()]);
          },
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  checkPopup() {
    try {
      // if there is an open popup, check if a redirect back to the app has happened
      if (this.popup && this.popup.location.href.indexOf(window.location.origin) === 0) {
        let searchParams = new URLSearchParams(this.popup.location.search);
        if (this.popup.location.href.indexOf(window.location.origin) === 0 &&
            searchParams.get('state') === this.randomState && searchParams.get('code')) {
          this.completeLogin(searchParams.get('provider')!, searchParams.get('code')!);
        }
        this.popup.close();
        this.randomState = null;
        this.popup = null;
      }
    } catch (error: any) {
      // ignore CORS errors
    }
  }

  setSession(authenticationResponse: AuthenticationResponse) {
    localStorage.setItem('access_token', authenticationResponse.accessToken!);
    if (authenticationResponse.refreshToken) {
        localStorage.setItem('refresh_token', authenticationResponse.refreshToken);
    } else {
        localStorage.removeItem('refresh_token');
    }
  }

  isLoggedIn() {
    // check token available
    if (!this.getToken()) {
      return false;
    }
    // check token not expired
    return this.getCurrentSeconds() < this.getTokenData().exp;
  }

  updateRefreshToken() {
    const refreshToken = localStorage.getItem('refresh_token');
    if (!refreshToken) {
      return;
    }
    if (this.getToken() && this.getCurrentSeconds() + this.updateIntervalSeconds < this.getTokenData().exp) {
      // token not expired yet
      return;
    }
    this.http.post<AuthenticationResponse>(this.refreshPath, { refreshToken })
        .subscribe({
          next: (data) => this.setSession(data),
          error: (error) => {
            if (error.status === 401) {
              // next action will trigger the login screen
              localStorage.removeItem('access_token');
              localStorage.removeItem('refresh_token');
            }
          }
        });
  }

  hasAnyRole(requiredRoles: string[]) {
    const tokenData = this.getTokenData();
    return requiredRoles.some((requiredRole) => tokenData.roles.includes(requiredRole));
  }

  getToken() {
    return localStorage.getItem('access_token');
  }

  getTokenData() {
    const token = this.getToken()!!;
    return JSON.parse(atob(token.split('.')[1]));
  }

  getCurrentSeconds() {
    return Math.floor((new Date()).getTime() / 1000);
  }

  logout() {
    if (this.isLoggedIn()) {
      this.loginSuccessUrl = '/';
    }
    localStorage.removeItem('access_token');
    localStorage.removeItem('refresh_token');
    this.router.navigate(['/login'], {
          state: {
            msgInfo: this.getMessage('logoutSuccess')
          }
        });
  }

  register(registrationRequest: RegistrationRequest) {
    return this.http.post(this.registerPath, registrationRequest);
  }

}
