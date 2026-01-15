import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { PublisherService } from 'app/publisher/publisher.service';
import { PublisherDTO } from 'app/publisher/publisher.model';


@Component({
  selector: 'app-publisher-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './publisher-list.component.html'})
export class PublisherListComponent implements OnInit, OnDestroy {

  publisherService = inject(PublisherService);
  errorHandler = inject(ErrorHandler);
  router = inject(Router);
  publishers?: PublisherDTO[];
  navigationSubscription?: Subscription;

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      confirm: $localize`:@@delete.confirm:Do you really want to delete this element? This cannot be undone.`,
      deleted: $localize`:@@publisher.delete.success:Publisher was removed successfully.`    };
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
    this.publisherService.getAllPublishers()
        .subscribe({
          next: (data) => this.publishers = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  confirmDelete(publisherId: number) {
    if (!confirm(this.getMessage('confirm'))) {
      return;
    }
    this.publisherService.deletePublisher(publisherId)
        .subscribe({
          next: () => this.router.navigate(['/publishers'], {
            state: {
              msgInfo: this.getMessage('deleted')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

}
