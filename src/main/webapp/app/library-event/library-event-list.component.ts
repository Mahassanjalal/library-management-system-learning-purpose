import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { LibraryEventService } from 'app/library-event/library-event.service';
import { LibraryEventDTO } from 'app/library-event/library-event.model';


@Component({
  selector: 'app-library-event-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './library-event-list.component.html'})
export class LibraryEventListComponent implements OnInit, OnDestroy {

  libraryEventService = inject(LibraryEventService);
  errorHandler = inject(ErrorHandler);
  router = inject(Router);
  libraryEvents?: LibraryEventDTO[];
  navigationSubscription?: Subscription;

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      confirm: $localize`:@@delete.confirm:Do you really want to delete this element? This cannot be undone.`,
      deleted: $localize`:@@libraryEvent.delete.success:Library Event was removed successfully.`    };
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
    this.libraryEventService.getAllLibraryEvents()
        .subscribe({
          next: (data) => this.libraryEvents = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  confirmDelete(eventId: number) {
    if (!confirm(this.getMessage('confirm'))) {
      return;
    }
    this.libraryEventService.deleteLibraryEvent(eventId)
        .subscribe({
          next: () => this.router.navigate(['/libraryEvents'], {
            state: {
              msgInfo: this.getMessage('deleted')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

}
