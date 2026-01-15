import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { FineService } from 'app/fine/fine.service';
import { FineDTO } from 'app/fine/fine.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { validNumeric } from 'app/common/utils';


@Component({
  selector: 'app-fine-add',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './fine-add.component.html'
})
export class FineAddComponent implements OnInit {

  fineService = inject(FineService);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  userValues?: Map<number,string>;
  borrowingValues?: Map<number,string>;

  addForm = new FormGroup({
    fineAmount: new FormControl(null, [Validators.required, validNumeric(10, 2)]),
    fineDate: new FormControl(null),
    paymentStatus: new FormControl(null, [Validators.maxLength(255)]),
    user: new FormControl(null),
    borrowing: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      created: $localize`:@@fine.create.success:Fine was created successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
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
  }

  handleSubmit() {
    window.scrollTo(0, 0);
    this.addForm.markAllAsTouched();
    if (!this.addForm.valid) {
      return;
    }
    const data = new FineDTO(this.addForm.value);
    this.fineService.createFine(data)
        .subscribe({
          next: () => this.router.navigate(['/fines'], {
            state: {
              msgSuccess: this.getMessage('created')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.addForm, this.getMessage)
        });
  }

}
