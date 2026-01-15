import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'environments/environment';
import { PublisherDTO } from 'app/publisher/publisher.model';


@Injectable({
  providedIn: 'root',
})
export class PublisherService {

  http = inject(HttpClient);
  resourcePath = environment.apiPath + '/api/publishers';

  getAllPublishers() {
    return this.http.get<PublisherDTO[]>(this.resourcePath);
  }

  getPublisher(publisherId: number) {
    return this.http.get<PublisherDTO>(this.resourcePath + '/' + publisherId);
  }

  createPublisher(publisherDTO: PublisherDTO) {
    return this.http.post<number>(this.resourcePath, publisherDTO);
  }

  updatePublisher(publisherId: number, publisherDTO: PublisherDTO) {
    return this.http.put<number>(this.resourcePath + '/' + publisherId, publisherDTO);
  }

  deletePublisher(publisherId: number) {
    return this.http.delete(this.resourcePath + '/' + publisherId);
  }

}
