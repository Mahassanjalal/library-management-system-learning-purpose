import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { Subscription } from 'rxjs';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { CategoryService } from 'app/category/category.service';
import { CategoryDTO } from 'app/category/category.model';


@Component({
  selector: 'app-category-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './category-list.component.html'})
export class CategoryListComponent implements OnInit, OnDestroy {

  categoryService = inject(CategoryService);
  errorHandler = inject(ErrorHandler);
  router = inject(Router);
  categories?: CategoryDTO[];
  navigationSubscription?: Subscription;

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      confirm: $localize`:@@delete.confirm:Do you really want to delete this element? This cannot be undone.`,
      deleted: $localize`:@@category.delete.success:Category was removed successfully.`,
      'category.book.category.referenced': $localize`:@@category.book.category.referenced:This entity is still referenced by Book ${details?.id} via field Category.`,
      'category.book.bookCategoryCategories.referenced': $localize`:@@category.book.bookCategoryCategories.referenced:This entity is still referenced by Book ${details?.id} via field Book Category Categories.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.loadData();
    this.navigationSubscription = this.router.events.subscribe((event) => {
      if (event instanceof NavigationEnd) {
        this.loadData();
      }
    });
  }

  ngOnDestroy() {
    this.navigationSubscription!.unsubscribe();
  }
  
  loadData() {
    this.categoryService.getAllCategories()
        .subscribe({
          next: (data) => this.categories = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
  }

  confirmDelete(categoryId: number) {
    if (!confirm(this.getMessage('confirm'))) {
      return;
    }
    this.categoryService.deleteCategory(categoryId)
        .subscribe({
          next: () => this.router.navigate(['/categories'], {
            state: {
              msgInfo: this.getMessage('deleted')
            }
          }),
          error: (error) => {
            if (error.error?.code === 'REFERENCED') {
              const messageParts = error.error.message.split(',');
              this.router.navigate(['/categories'], {
                state: {
                  msgError: this.getMessage(messageParts[0], { id: messageParts[1] })
                }
              });
              return;
            }
            this.errorHandler.handleServerError(error.error)
          }
        });
  }

}
