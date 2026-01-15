import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { BranchService } from 'app/branch/branch.service';
import { BranchDTO } from 'app/branch/branch.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';


@Component({
  selector: 'app-branch-add',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './branch-add.component.html'
})
export class BranchAddComponent {

  branchService = inject(BranchService);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  addForm = new FormGroup({
    branchName: new FormControl(null, [Validators.required, Validators.maxLength(255)]),
    address: new FormControl(null),
    phoneNumber: new FormControl(null, [Validators.maxLength(15)]),
    email: new FormControl(null, [Validators.maxLength(100)])
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      created: $localize`:@@branch.create.success:Branch was created successfully.`
    };
    return messages[key];
  }

  handleSubmit() {
    window.scrollTo(0, 0);
    this.addForm.markAllAsTouched();
    if (!this.addForm.valid) {
      return;
    }
    const data = new BranchDTO(this.addForm.value);
    this.branchService.createBranch(data)
        .subscribe({
          next: () => this.router.navigate(['/branches'], {
            state: {
              msgSuccess: this.getMessage('created')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.addForm, this.getMessage)
        });
  }

}
