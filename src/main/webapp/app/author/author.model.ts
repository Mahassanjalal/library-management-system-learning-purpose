export class AuthorDTO {

  constructor(data:Partial<AuthorDTO>) {
    Object.assign(this, data);
  }

  authorId?: number|null;
  name?: string|null;

}
