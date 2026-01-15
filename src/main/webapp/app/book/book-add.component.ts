import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { BookService } from 'app/book/book.service';
import { BookDTO } from 'app/book/book.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';


@Component({
  selector: 'app-book-add',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './book-add.component.html'
})
export class BookAddComponent implements OnInit {

  bookService = inject(BookService);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  categoryValues?: Map<number,string>;
  bookAuthorAuthorsValues?: Map<number,string>;
  bookCategoryCategoriesValues?: Map<number,string>;

  addForm = new FormGroup({
    title: new FormControl(null, [Validators.required, Validators.maxLength(255)]),
    isbn: new FormControl(null, [Validators.required, Validators.maxLength(13)]),
    author: new FormControl(null, [Validators.required, Validators.maxLength(255)]),
    publisher: new FormControl(null, [Validators.maxLength(255)]),
    yearOfPublication: new FormControl(null),
    numberOfCopies: new FormControl(null),
    availableCopies: new FormControl(null),
    edition: new FormControl(null, [Validators.maxLength(50)]),
    language: new FormControl(null, [Validators.maxLength(50)]),
    description: new FormControl(null),
    category: new FormControl(null),
    bookAuthorAuthors: new FormControl([]),
    bookCategoryCategories: new FormControl([])
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      created: $localize`:@@book.create.success:Book was created successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.bookService.getCategoryValues()
        .subscribe({
          next: (data) => this.categoryValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.bookService.getBookAuthorAuthorsValues()
        .subscribe({
          next: (data) => this.bookAuthorAuthorsValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.bookService.getBookCategoryCategoriesValues()
        .subscribe({
          next: (data) => this.bookCategoryCategoriesValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  handleSubmit() {
    window.scrollTo(0, 0);
    this.addForm.markAllAsTouched();
    if (!this.addForm.valid) {
      return;
    }
    const data = new BookDTO(this.addForm.value);
    this.bookService.createBook(data)
        .subscribe({
          next: () => this.router.navigate(['/books'], {
            state: {
              msgSuccess: this.getMessage('created')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.addForm, this.getMessage)
        });
  }

}
