export class LibraryEventDTO {

  constructor(data:Partial<LibraryEventDTO>) {
    Object.assign(this, data);
  }

  eventId?: number|null;
  eventName?: string|null;
  eventDate?: string|null;
  description?: string|null;
  branch?: number|null;

}
