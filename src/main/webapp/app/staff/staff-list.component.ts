import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { StaffService } from 'app/staff/staff.service';
import { StaffDTO } from 'app/staff/staff.model';


@Component({
  selector: 'app-staff-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './staff-list.component.html'})
export class StaffListComponent implements OnInit, OnDestroy {

  staffService = inject(StaffService);
  errorHandler = inject(ErrorHandler);
  router = inject(Router);
  staffs?: StaffDTO[];
  navigationSubscription?: Subscription;

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      confirm: $localize`:@@delete.confirm:Do you really want to delete this element? This cannot be undone.`,
      deleted: $localize`:@@staff.delete.success:Staff was removed successfully.`    };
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
    this.staffService.getAllStaffs()
        .subscribe({
          next: (data) => this.staffs = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  confirmDelete(staffId: number) {
    if (!confirm(this.getMessage('confirm'))) {
      return;
    }
    this.staffService.deleteStaff(staffId)
        .subscribe({
          next: () => this.router.navigate(['/staffs'], {
            state: {
              msgInfo: this.getMessage('deleted')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

}
