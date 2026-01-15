import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { InputRowComponent } from 'app/common/input-row/input-row.component';
import { PublisherService } from 'app/publisher/publisher.service';
import { PublisherDTO } from 'app/publisher/publisher.model';
import { ErrorHandler } from 'app/common/error-handler.injectable';


@Component({
  selector: 'app-publisher-add',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, InputRowComponent],
  templateUrl: './publisher-add.component.html'
})
export class PublisherAddComponent {

  publisherService = inject(PublisherService);
  router = inject(Router);
  errorHandler = inject(ErrorHandler);

  addForm = new FormGroup({
    name: new FormControl(null, [Validators.required, Validators.maxLength(255)]),
    address: new FormControl(null),
    phone: new FormControl(null, [Validators.maxLength(15)]),
    email: new FormControl(null, [Validators.maxLength(100)])
  }, { updateOn: 'submit' });

  getMessage(key: string, details?: any) {
    const messages: Record<string, string> = {
      created: $localize`:@@publisher.create.success:Publisher was created successfully.`
    };
    return messages[key];
  }

  handleSubmit() {
    window.scrollTo(0, 0);
    this.addForm.markAllAsTouched();
    if (!this.addForm.valid) {
      return;
    }
    const data = new PublisherDTO(this.addForm.value);
    this.publisherService.createPublisher(data)
        .subscribe({
          next: () => this.router.navigate(['/publishers'], {
            state: {
              msgSuccess: this.getMessage('created')
            }
          }),
          error: (error) => this.errorHandler.handleServerError(error.error, this.addForm, this.getMessage)
        });
  }

}
