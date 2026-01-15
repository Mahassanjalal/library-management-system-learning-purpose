export class PublisherDTO {

  constructor(data:Partial<PublisherDTO>) {
    Object.assign(this, data);
  }

  publisherId?: number|null;
  name?: string|null;
  address?: string|null;
  phone?: string|null;
  email?: string|null;

}
