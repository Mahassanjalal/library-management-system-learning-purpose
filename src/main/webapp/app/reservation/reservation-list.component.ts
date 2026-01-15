import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { ReservationService } from 'app/reservation/reservation.service';
import { ReservationDTO } from 'app/reservation/reservation.model';


@Component({
  selector: 'app-reservation-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './reservation-list.component.html'})
export class ReservationListComponent implements OnInit, OnDestroy {

  reservationService = inject(ReservationService);
  errorHandler = inject(ErrorHandler);
  router = inject(Router);
  reservations?: ReservationDTO[];
  navigationSubscription?: Subscription;

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      confirm: $localize`:@@delete.confirm:Do you really want to delete this element? This cannot be undone.`,
      deleted: $localize`:@@reservation.delete.success:Reservation was removed successfully.`    };
    return messages[key];
  }

  ngOnInit() {
    this.loadData();
    this.navigationSubscription = this.router.events.subscribe((event) => {
      if (event instanceof NavigationEnd) {
        this.loadData();
      }
    });
  }

  ngOnDestroy() {
    this.navigationSubscription!.unsubscribe();
  }
  
  loadData() {
    this.reservationService.getAllReservations()
        .subscribe({
          next: (data) => this.reservations = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  confirmDelete(reservationId: number) {
    if (!confirm(this.getMessage('confirm'))) {
      return;
    }
    this.reservationService.deleteReservation(reservationId)
        .subscribe({
          next: () => this.router.navigate(['/reservations'], {
            state: {
              msgInfo: this.getMessage('deleted')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

}
