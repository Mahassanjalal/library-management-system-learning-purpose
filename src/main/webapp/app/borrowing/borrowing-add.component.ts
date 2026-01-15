import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { BorrowingService } from 'app/borrowing/borrowing.service';
import { BorrowingDTO } from 'app/borrowing/borrowing.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';


@Component({
  selector: 'app-borrowing-add',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './borrowing-add.component.html'
})
export class BorrowingAddComponent implements OnInit {

  borrowingService = inject(BorrowingService);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  userValues?: Map<number,string>;
  bookValues?: Map<number,string>;

  addForm = new FormGroup({
    borrowDate: new FormControl(null),
    dueDate: new FormControl(null),
    returnDate: new FormControl(null),
    status: new FormControl(null, [Validators.maxLength(255)]),
    user: new FormControl(null),
    book: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      created: $localize`:@@borrowing.create.success:Borrowing was created successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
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
  }

  handleSubmit() {
    window.scrollTo(0, 0);
    this.addForm.markAllAsTouched();
    if (!this.addForm.valid) {
      return;
    }
    const data = new BorrowingDTO(this.addForm.value);
    this.borrowingService.createBorrowing(data)
        .subscribe({
          next: () => this.router.navigate(['/borrowings'], {
            state: {
              msgSuccess: this.getMessage('created')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.addForm, this.getMessage)
        });
  }

}
