import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { LibraryEventService } from 'app/library-event/library-event.service';
import { LibraryEventDTO } from 'app/library-event/library-event.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { updateForm } from 'app/common/utils';


@Component({
  selector: 'app-library-event-edit',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './library-event-edit.component.html'
})
export class LibraryEventEditComponent implements OnInit {

  libraryEventService = inject(LibraryEventService);
  route = inject(ActivatedRoute);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  branchValues?: Map<number,string>;
  currentEventId?: number;

  editForm = new FormGroup({
    eventId: new FormControl({ value: null, disabled: true }),
    eventName: new FormControl(null, [Validators.required, Validators.maxLength(255)]),
    eventDate: new FormControl(null, [Validators.required]),
    description: new FormControl(null),
    branch: new FormControl(null)
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      updated: $localize`:@@libraryEvent.update.success:Library Event was updated successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.currentEventId = +this.route.snapshot.params['eventId'];
    this.libraryEventService.getBranchValues()
        .subscribe({
          next: (data) => this.branchValues = data,
          error: (error) => this.errorHandler.handleServerError(error.error)
        });
    this.libraryEventService.getLibraryEvent(this.currentEventId!)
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
    const data = new LibraryEventDTO(this.editForm.value);
    this.libraryEventService.updateLibraryEvent(this.currentEventId!, data)
        .subscribe({
          next: () => this.router.navigate(['/libraryEvents'], {
            state: {
              msgSuccess: this.getMessage('updated')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.editForm, this.getMessage)
        });
  }

}
