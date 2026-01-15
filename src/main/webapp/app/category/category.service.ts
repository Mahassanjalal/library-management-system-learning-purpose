import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { CategoryDTO } from 'app/category/category.model';


@Injectable({
  providedIn: 'root',
})
export class CategoryService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/categories';

  getAllCategories() {
    return this.http.get<CategoryDTO[]>(this.resourcePath);
  }

  getCategory(categoryId: number) {
    return this.http.get<CategoryDTO>(this.resourcePath + '/' + categoryId);
  }

  createCategory(categoryDTO: CategoryDTO) {
    return this.http.post<number>(this.resourcePath, categoryDTO);
  }

  updateCategory(categoryId: number, categoryDTO: CategoryDTO) {
    return this.http.put<number>(this.resourcePath + '/' + categoryId, categoryDTO);
  }

  deleteCategory(categoryId: number) {
    return this.http.delete(this.resourcePath + '/' + categoryId);
  }

}
