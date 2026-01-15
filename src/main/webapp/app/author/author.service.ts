import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { AuthorDTO } from 'app/author/author.model';


@Injectable({
  providedIn: 'root',
})
export class AuthorService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/authors';

  getAllAuthors() {
    return this.http.get<AuthorDTO[]>(this.resourcePath);
  }

  getAuthor(authorId: number) {
    return this.http.get<AuthorDTO>(this.resourcePath + '/' + authorId);
  }

  createAuthor(authorDTO: AuthorDTO) {
    return this.http.post<number>(this.resourcePath, authorDTO);
  }

  updateAuthor(authorId: number, authorDTO: AuthorDTO) {
    return this.http.put<number>(this.resourcePath + '/' + authorId, authorDTO);
  }

  deleteAuthor(authorId: number) {
    return this.http.delete(this.resourcePath + '/' + authorId);
  }

}
