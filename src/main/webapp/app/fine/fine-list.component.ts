import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { FineService } from 'app/fine/fine.service';
import { FineDTO } from 'app/fine/fine.model';


@Component({
  selector: 'app-fine-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './fine-list.component.html'})
export class FineListComponent implements OnInit, OnDestroy {

  fineService = inject(FineService);
  errorHandler = inject(ErrorHandler);
  router = inject(Router);
  fines?: FineDTO[];
  navigationSubscription?: Subscription;

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      confirm: $localize`:@@delete.confirm:Do you really want to delete this element? This cannot be undone.`,
      deleted: $localize`:@@fine.delete.success:Fine was removed successfully.`    };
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
    this.fineService.getAllFines()
        .subscribe({
          next: (data) => this.fines = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  confirmDelete(fineId: number) {
    if (!confirm(this.getMessage('confirm'))) {
      return;
    }
    this.fineService.deleteFine(fineId)
        .subscribe({
          next: () => this.router.navigate(['/fines'], {
            state: {
              msgInfo: this.getMessage('deleted')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

}
