import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { PublisherService } from 'app/publisher/publisher.service';
import { PublisherDTO } from 'app/publisher/publisher.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';
import { updateForm } from 'app/common/utils';


@Component({
  selector: 'app-publisher-edit',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './publisher-edit.component.html'
})
export class PublisherEditComponent implements OnInit {

  publisherService = inject(PublisherService);
  route = inject(ActivatedRoute);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  currentPublisherId?: number;

  editForm = new FormGroup({
    publisherId: new FormControl({ value: null, disabled: true }),
    name: new FormControl(null, [Validators.required, Validators.maxLength(255)]),
    address: new FormControl(null),
    phone: new FormControl(null, [Validators.maxLength(15)]),
    email: new FormControl(null, [Validators.maxLength(100)])
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      updated: $localize`:@@publisher.update.success:Publisher was updated successfully.`
    };
    return messages[key];
  }

  ngOnInit() {
    this.currentPublisherId = +this.route.snapshot.params['publisherId'];
    this.publisherService.getPublisher(this.currentPublisherId!)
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
    const data = new PublisherDTO(this.editForm.value);
    this.publisherService.updatePublisher(this.currentPublisherId!, data)
        .subscribe({
          next: () => this.router.navigate(['/publishers'], {
            state: {
              msgSuccess: this.getMessage('updated')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.editForm, this.getMessage)
        });
  }

}
