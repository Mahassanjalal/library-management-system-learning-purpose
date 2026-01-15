export class CategoryDTO {

  constructor(data:Partial<CategoryDTO>) {
    Object.assign(this, data);
  }

  categoryId?: number|null;
  categoryName?: string|null;

}
