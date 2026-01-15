import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { StaffService } from 'app/staff/staff.service';
import { StaffDTO } from 'app/staff/staff.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { updateForm } from 'app/common/utils';


@Component({
  selector: 'app-staff-edit',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './staff-edit.component.html'
})
export class StaffEditComponent implements OnInit {

  staffService = inject(StaffService);
  route = inject(ActivatedRoute);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  userValues?: Map<number,string>;
  currentStaffId?: number;

  editForm = new FormGroup({
    staffId: new FormControl({ value: null, disabled: true }),
    role: new FormControl(null, [Validators.required, Validators.maxLength(50)]),
    employmentDate: new FormControl(null),
    user: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      updated: $localize`:@@staff.update.success:Staff was updated successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.currentStaffId = +this.route.snapshot.params['staffId'];
    this.staffService.getUserValues()
        .subscribe({
          next: (data) => this.userValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.staffService.getStaff(this.currentStaffId!)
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
    const data = new StaffDTO(this.editForm.value);
    this.staffService.updateStaff(this.currentStaffId!, data)
        .subscribe({
          next: () => this.router.navigate(['/staffs'], {
            state: {
              msgSuccess: this.getMessage('updated')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.editForm, this.getMessage)
        });
  }

}
