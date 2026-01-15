import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { BookCopyService } from 'app/book-copy/book-copy.service';
import { BookCopyDTO } from 'app/book-copy/book-copy.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';


@Component({
  selector: 'app-book-copy-add',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './book-copy-add.component.html'
})
export class BookCopyAddComponent implements OnInit {

  bookCopyService = inject(BookCopyService);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  bookValues?: Map<number,string>;
  branchValues?: Map<number,string>;

  addForm = new FormGroup({
    status: new FormControl(null, [Validators.maxLength(255)]),
    book: new FormControl(null),
    branch: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      created: $localize`:@@bookCopy.create.success:Book Copy was created successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.bookCopyService.getBookValues()
        .subscribe({
          next: (data) => this.bookValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.bookCopyService.getBranchValues()
        .subscribe({
          next: (data) => this.branchValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  handleSubmit() {
    window.scrollTo(0, 0);
    this.addForm.markAllAsTouched();
    if (!this.addForm.valid) {
      return;
    }
    const data = new BookCopyDTO(this.addForm.value);
    this.bookCopyService.createBookCopy(data)
        .subscribe({
          next: () => this.router.navigate(['/bookCopies'], {
            state: {
              msgSuccess: this.getMessage('created')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.addForm, this.getMessage)
        });
  }

}
