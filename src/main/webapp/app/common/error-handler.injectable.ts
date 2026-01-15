import { inject, Injectable } from '@angular/core';
import { FormGroup, ValidationErrors } from '@angular/forms';
import { Router } from '@angular/router';


@Injectable({
  providedIn: 'root'
})
export class ErrorHandler {

  router = inject(Router);

  /**
   * Handle server errors and show the error page if required. If provided, write all field errors
   * from the server response to the matching form fields. Resolves the error message from the
   * errorMessages map if available.
   */
  handleServerError(error: ErrorResponse, group?: FormGroup, getMessage?: (key: string) => string) {
    // show general error page
    if (!error || !error.fieldErrors) {
      this.router.navigate(['/error'], {
            state: {
              errorStatus: error?.status ? '' + error.status : '503'
            }
          });
      return;
    }

    // collect errors for each field
    const errorsMap: Record<string, ValidationErrors> = {};
    for (const fieldError of error.fieldErrors) {
      const fieldName = fieldError.property;
      if (!errorsMap[fieldName]) {
        errorsMap[fieldName] = {};
      }
      // look for message under key <fieldName>.<code> or <code>
      // use global error message or error code as fallback
      let errorMessage = getGlobalErrorMessage(fieldError.code) || fieldError.code;
      if (getMessage) {
        errorMessage = getMessage(fieldError.property + '.' + fieldError.code) ||
            getMessage(fieldError.code) || errorMessage;
      }
      errorsMap[fieldName][fieldError.code] = errorMessage;
    }
    // write errors to fields
    for (const [key, value] of Object.entries(errorsMap)) {
      group?.get(key)?.setErrors(value);
    }
  }

  /**
   * Update all controls of the provided form group with the given data.
   */
  updateForm(group: FormGroup, data: any) {
    for (const field in group.controls) {
      const control = group.get(field)!;
      const value = data[field] || null;
      control.setValue(value);
    }
  }

}

/**
 * Get an error message for a set of defined keys. Optional parameters can be used within
 * each message (for example with ${value}).
 */
export function getGlobalErrorMessage(key: string, details?: any) {
  let globalErrorMessages: Record<string, string> = {
    required: $localize`:@@required:Please provide a value.`,
    maxlength: $localize`:@@maxlength:Your value must have a length of less then ${details?.requiredLength} characters.`,
    validUuid: $localize`:@@valid.uuid:Please provide a valid UUID, for example "e5f4de21-2839-3472-b8e2-c3c21b24b756".`,
    validNumeric: $localize`:@@valid.numeric.format:Please provide a valid numeric number.`,
    validNumericDigits: $localize`:@@valid.numeric.digits:Your provided value is out of the valid range: <${details?.precision} digits>.<${details?.scale} digits> expected.`,
    validOffsetDateTime: $localize`:@@valid.offsetDateTime:Please provide a valid date with offset, for example "2026-01-23T14:55:00+01:00".`,
    REQUIRED_NOT_NULL: $localize`:@@required:Please provide a value.`,
    INVALID_EMAIL: $localize`:@@valid.email:Please provide a valid e-mail address.`
  };
  return globalErrorMessages[key];
}

interface FieldError {

  code: string;
  property: string;
  message: string;
  rejectedValue: any|null;
  path: string|null;

}

interface ErrorResponse {

  status: number;
  code: string;
  message: string;
  fieldErrors?: FieldError[];

}
