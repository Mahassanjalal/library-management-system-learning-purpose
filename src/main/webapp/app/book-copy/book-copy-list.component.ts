import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { BookCopyService } from 'app/book-copy/book-copy.service';
import { BookCopyDTO } from 'app/book-copy/book-copy.model';


@Component({
  selector: 'app-book-copy-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './book-copy-list.component.html'})
export class BookCopyListComponent implements OnInit, OnDestroy {

  bookCopyService = inject(BookCopyService);
  errorHandler = inject(ErrorHandler);
  router = inject(Router);
  bookCopies?: BookCopyDTO[];
  navigationSubscription?: Subscription;

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      confirm: $localize`:@@delete.confirm:Do you really want to delete this element? This cannot be undone.`,
      deleted: $localize`:@@bookCopy.delete.success:Book Copy was removed successfully.`    };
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
    this.bookCopyService.getAllBookCopies()
        .subscribe({
          next: (data) => this.bookCopies = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  confirmDelete(copyId: number) {
    if (!confirm(this.getMessage('confirm'))) {
      return;
    }
    this.bookCopyService.deleteBookCopy(copyId)
        .subscribe({
          next: () => this.router.navigate(['/bookCopies'], {
            state: {
              msgInfo: this.getMessage('deleted')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

}
