import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { FineService } from 'app/fine/fine.service';
import { FineDTO } from 'app/fine/fine.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { updateForm, validNumeric } from 'app/common/utils';


@Component({
  selector: 'app-fine-edit',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './fine-edit.component.html'
})
export class FineEditComponent implements OnInit {

  fineService = inject(FineService);
  route = inject(ActivatedRoute);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  userValues?: Map<number,string>;
  borrowingValues?: Map<number,string>;
  currentFineId?: number;

  editForm = new FormGroup({
    fineId: new FormControl({ value: null, disabled: true }),
    fineAmount: new FormControl(null, [Validators.required, validNumeric(10, 2)]),
    fineDate: new FormControl(null),
    paymentStatus: new FormControl(null, [Validators.maxLength(255)]),
    user: new FormControl(null),
    borrowing: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      updated: $localize`:@@fine.update.success:Fine was updated successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.currentFineId = +this.route.snapshot.params['fineId'];
    this.fineService.getUserValues()
        .subscribe({
          next: (data) => this.userValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.fineService.getBorrowingValues()
        .subscribe({
          next: (data) => this.borrowingValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.fineService.getFine(this.currentFineId!)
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
    const data = new FineDTO(this.editForm.value);
    this.fineService.updateFine(this.currentFineId!, data)
        .subscribe({
          next: () => this.router.navigate(['/fines'], {
            state: {
              msgSuccess: this.getMessage('updated')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.editForm, this.getMessage)
        });
  }

}
