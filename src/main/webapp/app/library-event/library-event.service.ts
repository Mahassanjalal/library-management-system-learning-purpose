import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { LibraryEventDTO } from 'app/library-event/library-event.model';
import { map } from 'rxjs';
import { transformRecordToMap } from 'app/common/utils';


@Injectable({
  providedIn: 'root',
})
export class LibraryEventService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/libraryEvents';

  getAllLibraryEvents() {
    return this.http.get<LibraryEventDTO[]>(this.resourcePath);
  }

  getLibraryEvent(eventId: number) {
    return this.http.get<LibraryEventDTO>(this.resourcePath + '/' + eventId);
  }

  createLibraryEvent(libraryEventDTO: LibraryEventDTO) {
    return this.http.post<number>(this.resourcePath, libraryEventDTO);
  }

  updateLibraryEvent(eventId: number, libraryEventDTO: LibraryEventDTO) {
    return this.http.put<number>(this.resourcePath + '/' + eventId, libraryEventDTO);
  }

  deleteLibraryEvent(eventId: number) {
    return this.http.delete(this.resourcePath + '/' + eventId);
  }

  getBranchValues() {
    return this.http.get<Record<string, string>>(this.resourcePath + '/branchValues')
        .pipe(map(transformRecordToMap));
  }

}
