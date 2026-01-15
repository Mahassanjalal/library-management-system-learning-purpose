import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { ReservationService } from 'app/reservation/reservation.service';
import { ReservationDTO } from 'app/reservation/reservation.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { updateForm } from 'app/common/utils';


@Component({
  selector: 'app-reservation-edit',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './reservation-edit.component.html'
})
export class ReservationEditComponent implements OnInit {

  reservationService = inject(ReservationService);
  route = inject(ActivatedRoute);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  userValues?: Map<number,string>;
  bookValues?: Map<number,string>;
  currentReservationId?: number;

  editForm = new FormGroup({
    reservationId: new FormControl({ value: null, disabled: true }),
    reservationDate: new FormControl(null),
    status: new FormControl(null, [Validators.maxLength(255)]),
    user: new FormControl(null),
    book: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      updated: $localize`:@@reservation.update.success:Reservation was updated successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.currentReservationId = +this.route.snapshot.params['reservationId'];
    this.reservationService.getUserValues()
        .subscribe({
          next: (data) => this.userValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.reservationService.getBookValues()
        .subscribe({
          next: (data) => this.bookValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.reservationService.getReservation(this.currentReservationId!)
        .subscribe({
          next: (data) => updateForm(this.editForm, data),
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  handleSubmit() {
    window.scrollTo(0, 0);
    this.editForm.markAllAsTouched();
    if (!this.editForm.valid) {
      return;
    }
    const data = new ReservationDTO(this.editForm.value);
    this.reservationService.updateReservation(this.currentReservationId!, data)
        .subscribe({
          next: () => this.router.navigate(['/reservations'], {
            state: {
              msgSuccess: this.getMessage('updated')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.editForm, this.getMessage)
        });
  }

}
