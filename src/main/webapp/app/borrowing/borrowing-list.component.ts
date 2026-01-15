import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { BorrowingService } from 'app/borrowing/borrowing.service';
import { BorrowingDTO } from 'app/borrowing/borrowing.model';


@Component({
  selector: 'app-borrowing-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './borrowing-list.component.html'})
export class BorrowingListComponent implements OnInit, OnDestroy {

  borrowingService = inject(BorrowingService);
  errorHandler = inject(ErrorHandler);
  router = inject(Router);
  borrowings?: BorrowingDTO[];
  navigationSubscription?: Subscription;

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      confirm: $localize`:@@delete.confirm:Do you really want to delete this element? This cannot be undone.`,
      deleted: $localize`:@@borrowing.delete.success:Borrowing was removed successfully.`,
      'borrowing.fine.borrowing.referenced': $localize`:@@borrowing.fine.borrowing.referenced:This entity is still referenced by Fine ${details?.id} via field Borrowing.`
    };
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
    this.borrowingService.getAllBorrowings()
        .subscribe({
          next: (data) => this.borrowings = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  confirmDelete(borrowingId: number) {
    if (!confirm(this.getMessage('confirm'))) {
      return;
    }
    this.borrowingService.deleteBorrowing(borrowingId)
        .subscribe({
          next: () => this.router.navigate(['/borrowings'], {
            state: {
              msgInfo: this.getMessage('deleted')
            }
          }),
          error: (error) => {
            if (error.error?.code === 'REFERENCED') {
              const messageParts = error.error.message.split(',');
              this.router.navigate(['/borrowings'], {
                state: {
                  msgError: this.getMessage(messageParts[0], { id: messageParts[1] })
                }
              });
              return;
            }
            this.errorHandler.handleServerError(error.error)
          }
        });
  }

}
