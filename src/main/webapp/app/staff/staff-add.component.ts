import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { StaffService } from 'app/staff/staff.service';
import { StaffDTO } from 'app/staff/staff.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';


@Component({
  selector: 'app-staff-add',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './staff-add.component.html'
})
export class StaffAddComponent implements OnInit {

  staffService = inject(StaffService);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  userValues?: Map<number,string>;

  addForm = new FormGroup({
    role: new FormControl(null, [Validators.required, Validators.maxLength(50)]),
    employmentDate: new FormControl(null),
    user: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      created: $localize`:@@staff.create.success:Staff was created successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.staffService.getUserValues()
        .subscribe({
          next: (data) => this.userValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  handleSubmit() {
    window.scrollTo(0, 0);
    this.addForm.markAllAsTouched();
    if (!this.addForm.valid) {
      return;
    }
    const data = new StaffDTO(this.addForm.value);
    this.staffService.createStaff(data)
        .subscribe({
          next: () => this.router.navigate(['/staffs'], {
            state: {
              msgSuccess: this.getMessage('created')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.addForm, this.getMessage)
        });
  }

}
