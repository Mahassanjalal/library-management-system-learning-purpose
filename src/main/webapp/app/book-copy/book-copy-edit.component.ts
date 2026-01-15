import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { BookCopyService } from 'app/book-copy/book-copy.service';
import { BookCopyDTO } from 'app/book-copy/book-copy.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { updateForm } from 'app/common/utils';


@Component({
  selector: 'app-book-copy-edit',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './book-copy-edit.component.html'
})
export class BookCopyEditComponent implements OnInit {

  bookCopyService = inject(BookCopyService);
  route = inject(ActivatedRoute);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  bookValues?: Map<number,string>;
  branchValues?: Map<number,string>;
  currentCopyId?: number;

  editForm = new FormGroup({
    copyId: new FormControl({ value: null, disabled: true }),
    status: new FormControl(null, [Validators.maxLength(255)]),
    book: new FormControl(null),
    branch: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      updated: $localize`:@@bookCopy.update.success:Book Copy was updated successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.currentCopyId = +this.route.snapshot.params['copyId'];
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
    this.bookCopyService.getBookCopy(this.currentCopyId!)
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
    const data = new BookCopyDTO(this.editForm.value);
    this.bookCopyService.updateBookCopy(this.currentCopyId!, data)
        .subscribe({
          next: () => this.router.navigate(['/bookCopies'], {
            state: {
              msgSuccess: this.getMessage('updated')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.editForm, this.getMessage)
        });
  }

}
