import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { BorrowingService } from 'app/borrowing/borrowing.service';
import { BorrowingDTO } from 'app/borrowing/borrowing.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { updateForm } from 'app/common/utils';


@Component({
  selector: 'app-borrowing-edit',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './borrowing-edit.component.html'
})
export class BorrowingEditComponent implements OnInit {

  borrowingService = inject(BorrowingService);
  route = inject(ActivatedRoute);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  userValues?: Map<number,string>;
  bookValues?: Map<number,string>;
  currentBorrowingId?: number;

  editForm = new FormGroup({
    borrowingId: new FormControl({ value: null, disabled: true }),
    borrowDate: new FormControl(null),
    dueDate: new FormControl(null),
    returnDate: new FormControl(null),
    status: new FormControl(null, [Validators.maxLength(255)]),
    user: new FormControl(null),
    book: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      updated: $localize`:@@borrowing.update.success:Borrowing was updated successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.currentBorrowingId = +this.route.snapshot.params['borrowingId'];
    this.borrowingService.getUserValues()
        .subscribe({
          next: (data) => this.userValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.borrowingService.getBookValues()
        .subscribe({
          next: (data) => this.bookValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.borrowingService.getBorrowing(this.currentBorrowingId!)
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
    const data = new BorrowingDTO(this.editForm.value);
    this.borrowingService.updateBorrowing(this.currentBorrowingId!, data)
        .subscribe({
          next: () => this.router.navigate(['/borrowings'], {
            state: {
              msgSuccess: this.getMessage('updated')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.editForm, this.getMessage)
        });
  }

}
