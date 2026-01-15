import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { ReservationService } from 'app/reservation/reservation.service';
import { ReservationDTO } from 'app/reservation/reservation.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';


@Component({
  selector: 'app-reservation-add',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './reservation-add.component.html'
})
export class ReservationAddComponent implements OnInit {

  reservationService = inject(ReservationService);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  userValues?: Map<number,string>;
  bookValues?: Map<number,string>;

  addForm = new FormGroup({
    reservationDate: new FormControl(null),
    status: new FormControl(null, [Validators.maxLength(255)]),
    user: new FormControl(null),
    book: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      created: $localize`:@@reservation.create.success:Reservation was created successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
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
  }

  handleSubmit() {
    window.scrollTo(0, 0);
    this.addForm.markAllAsTouched();
    if (!this.addForm.valid) {
      return;
    }
    const data = new ReservationDTO(this.addForm.value);
    this.reservationService.createReservation(data)
        .subscribe({
          next: () => this.router.navigate(['/reservations'], {
            state: {
              msgSuccess: this.getMessage('created')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.addForm, this.getMessage)
        });
  }

}
