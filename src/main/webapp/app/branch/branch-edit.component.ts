import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { BranchService } from 'app/branch/branch.service';
import { BranchDTO } from 'app/branch/branch.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { updateForm } from 'app/common/utils';


@Component({
  selector: 'app-branch-edit',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './branch-edit.component.html'
})
export class BranchEditComponent implements OnInit {

  branchService = inject(BranchService);
  route = inject(ActivatedRoute);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  currentBranchId?: number;

  editForm = new FormGroup({
    branchId: new FormControl({ value: null, disabled: true }),
    branchName: new FormControl(null, [Validators.required, Validators.maxLength(255)]),
    address: new FormControl(null),
    phoneNumber: new FormControl(null, [Validators.maxLength(15)]),
    email: new FormControl(null, [Validators.maxLength(100)])
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      updated: $localize`:@@branch.update.success:Branch was updated successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.currentBranchId = +this.route.snapshot.params['branchId'];
    this.branchService.getBranch(this.currentBranchId!)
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
    const data = new BranchDTO(this.editForm.value);
    this.branchService.updateBranch(this.currentBranchId!, data)
        .subscribe({
          next: () => this.router.navigate(['/branches'], {
            state: {
              msgSuccess: this.getMessage('updated')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.editForm, this.getMessage)
        });
  }

}
