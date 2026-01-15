import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { BranchService } from 'app/branch/branch.service';
import { BranchDTO } from 'app/branch/branch.model';


@Component({
  selector: 'app-branch-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './branch-list.component.html'})
export class BranchListComponent implements OnInit, OnDestroy {

  branchService = inject(BranchService);
  errorHandler = inject(ErrorHandler);
  router = inject(Router);
  branches?: BranchDTO[];
  navigationSubscription?: Subscription;

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      confirm: $localize`:@@delete.confirm:Do you really want to delete this element? This cannot be undone.`,
      deleted: $localize`:@@branch.delete.success:Branch was removed successfully.`,
      'branch.bookCopy.branch.referenced': $localize`:@@branch.bookCopy.branch.referenced:This entity is still referenced by Book Copy ${details?.id} via field Branch.`,
      'branch.libraryEvent.branch.referenced': $localize`:@@branch.libraryEvent.branch.referenced:This entity is still referenced by Library Event ${details?.id} via field Branch.`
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
    this.branchService.getAllBranches()
        .subscribe({
          next: (data) => this.branches = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  confirmDelete(branchId: number) {
    if (!confirm(this.getMessage('confirm'))) {
      return;
    }
    this.branchService.deleteBranch(branchId)
        .subscribe({
          next: () => this.router.navigate(['/branches'], {
            state: {
              msgInfo: this.getMessage('deleted')
            }
          }),
          error: (error) => {
            if (error.error?.code === 'REFERENCED') {
              const messageParts = error.error.message.split(',');
              this.router.navigate(['/branches'], {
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
