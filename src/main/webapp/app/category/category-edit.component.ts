import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { CategoryService } from 'app/category/category.service';
import { CategoryDTO } from 'app/category/category.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { updateForm } from 'app/common/utils';


@Component({
  selector: 'app-category-edit',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './category-edit.component.html'
})
export class CategoryEditComponent implements OnInit {

  categoryService = inject(CategoryService);
  route = inject(ActivatedRoute);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  currentCategoryId?: number;

  editForm = new FormGroup({
    categoryId: new FormControl({ value: null, disabled: true }),
    categoryName: new FormControl(null, [Validators.required, Validators.maxLength(100)])
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      updated: $localize`:@@category.update.success:Category was updated successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.currentCategoryId = +this.route.snapshot.params['categoryId'];
    this.categoryService.getCategory(this.currentCategoryId!)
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
    const data = new CategoryDTO(this.editForm.value);
    this.categoryService.updateCategory(this.currentCategoryId!, data)
        .subscribe({
          next: () => this.router.navigate(['/categories'], {
            state: {
              msgSuccess: this.getMessage('updated')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.editForm, this.getMessage)
        });
  }

}
