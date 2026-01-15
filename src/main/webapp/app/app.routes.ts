import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { UserListComponent } from './user/user-list.component';
import { UserAddComponent } from './user/user-add.component';
import { UserEditComponent } from './user/user-edit.component';
import { BookListComponent } from './book/book-list.component';
import { BookAddComponent } from './book/book-add.component';
import { BookEditComponent } from './book/book-edit.component';
import { CategoryListComponent } from './category/category-list.component';
import { CategoryAddComponent } from './category/category-add.component';
import { CategoryEditComponent } from './category/category-edit.component';
import { BorrowingListComponent } from './borrowing/borrowing-list.component';
import { BorrowingAddComponent } from './borrowing/borrowing-add.component';
import { BorrowingEditComponent } from './borrowing/borrowing-edit.component';
import { ReservationListComponent } from './reservation/reservation-list.component';
import { ReservationAddComponent } from './reservation/reservation-add.component';
import { ReservationEditComponent } from './reservation/reservation-edit.component';
import { FineListComponent } from './fine/fine-list.component';
import { FineAddComponent } from './fine/fine-add.component';
import { FineEditComponent } from './fine/fine-edit.component';
import { StaffListComponent } from './staff/staff-list.component';
import { StaffAddComponent } from './staff/staff-add.component';
import { StaffEditComponent } from './staff/staff-edit.component';
import { PublisherListComponent } from './publisher/publisher-list.component';
import { PublisherAddComponent } from './publisher/publisher-add.component';
import { PublisherEditComponent } from './publisher/publisher-edit.component';
import { AuthorListComponent } from './author/author-list.component';
import { AuthorAddComponent } from './author/author-add.component';
import { AuthorEditComponent } from './author/author-edit.component';
import { BranchListComponent } from './branch/branch-list.component';
import { BranchAddComponent } from './branch/branch-add.component';
import { BranchEditComponent } from './branch/branch-edit.component';
import { BookCopyListComponent } from './book-copy/book-copy-list.component';
import { BookCopyAddComponent } from './book-copy/book-copy-add.component';
import { BookCopyEditComponent } from './book-copy/book-copy-edit.component';
import { LibraryEventListComponent } from './library-event/library-event-list.component';
import { LibraryEventAddComponent } from './library-event/library-event-add.component';
import { LibraryEventEditComponent } from './library-event/library-event-edit.component';
import { AuthenticationComponent } from './security/authentication.component';
import { PasswordResetStartComponent } from './security/passwordReset.start.component';
import { PasswordResetCompleteComponent } from './security/passwordReset.complete.component';
import { RegistrationComponent } from './security/registration.component';
import { ErrorComponent } from './error/error.component';
import { AuthenticationService, USER, ADMIN } from 'app/security/authentication.service';


export const routes: Routes = [
  {
    path: '',
    component: HomeComponent,
    title: $localize`:@@home.index.headline:Welcome to your new app!`,
    data: {
      roles: [USER]
    }
  },
  {
    path: 'users',
    component: UserListComponent,
    title: $localize`:@@user.list.headline:Users`,
    data: {
      roles: [ADMIN]
    }
  },
  {
    path: 'users/add',
    component: UserAddComponent,
    title: $localize`:@@user.add.headline:Add User`,
    data: {
      roles: [ADMIN]
    }
  },
  {
    path: 'users/edit/:userId',
    component: UserEditComponent,
    title: $localize`:@@user.edit.headline:Edit User`,
    data: {
      roles: [ADMIN]
    }
  },
  {
    path: 'books',
    component: BookListComponent,
    title: $localize`:@@book.list.headline:Books`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'books/add',
    component: BookAddComponent,
    title: $localize`:@@book.add.headline:Add Book`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'books/edit/:bookId',
    component: BookEditComponent,
    title: $localize`:@@book.edit.headline:Edit Book`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'categories',
    component: CategoryListComponent,
    title: $localize`:@@category.list.headline:Categories`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'categories/add',
    component: CategoryAddComponent,
    title: $localize`:@@category.add.headline:Add Category`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'categories/edit/:categoryId',
    component: CategoryEditComponent,
    title: $localize`:@@category.edit.headline:Edit Category`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'borrowings',
    component: BorrowingListComponent,
    title: $localize`:@@borrowing.list.headline:Borrowings`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'borrowings/add',
    component: BorrowingAddComponent,
    title: $localize`:@@borrowing.add.headline:Add Borrowing`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'borrowings/edit/:borrowingId',
    component: BorrowingEditComponent,
    title: $localize`:@@borrowing.edit.headline:Edit Borrowing`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'reservations',
    component: ReservationListComponent,
    title: $localize`:@@reservation.list.headline:Reservations`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'reservations/add',
    component: ReservationAddComponent,
    title: $localize`:@@reservation.add.headline:Add Reservation`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'reservations/edit/:reservationId',
    component: ReservationEditComponent,
    title: $localize`:@@reservation.edit.headline:Edit Reservation`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'fines',
    component: FineListComponent,
    title: $localize`:@@fine.list.headline:Fines`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'fines/add',
    component: FineAddComponent,
    title: $localize`:@@fine.add.headline:Add Fine`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'fines/edit/:fineId',
    component: FineEditComponent,
    title: $localize`:@@fine.edit.headline:Edit Fine`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'staffs',
    component: StaffListComponent,
    title: $localize`:@@staff.list.headline:Staffs`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'staffs/add',
    component: StaffAddComponent,
    title: $localize`:@@staff.add.headline:Add Staff`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'staffs/edit/:staffId',
    component: StaffEditComponent,
    title: $localize`:@@staff.edit.headline:Edit Staff`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'publishers',
    component: PublisherListComponent,
    title: $localize`:@@publisher.list.headline:Publishers`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'publishers/add',
    component: PublisherAddComponent,
    title: $localize`:@@publisher.add.headline:Add Publisher`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'publishers/edit/:publisherId',
    component: PublisherEditComponent,
    title: $localize`:@@publisher.edit.headline:Edit Publisher`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'authors',
    component: AuthorListComponent,
    title: $localize`:@@author.list.headline:Authors`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'authors/add',
    component: AuthorAddComponent,
    title: $localize`:@@author.add.headline:Add Author`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'authors/edit/:authorId',
    component: AuthorEditComponent,
    title: $localize`:@@author.edit.headline:Edit Author`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'branches',
    component: BranchListComponent,
    title: $localize`:@@branch.list.headline:Branches`,
    data: {
      roles: [ADMIN]
    }
  },
  {
    path: 'branches/add',
    component: BranchAddComponent,
    title: $localize`:@@branch.add.headline:Add Branch`,
    data: {
      roles: [ADMIN]
    }
  },
  {
    path: 'branches/edit/:branchId',
    component: BranchEditComponent,
    title: $localize`:@@branch.edit.headline:Edit Branch`,
    data: {
      roles: [ADMIN]
    }
  },
  {
    path: 'bookCopies',
    component: BookCopyListComponent,
    title: $localize`:@@bookCopy.list.headline:Book Copies`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'bookCopies/add',
    component: BookCopyAddComponent,
    title: $localize`:@@bookCopy.add.headline:Add Book Copy`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'bookCopies/edit/:copyId',
    component: BookCopyEditComponent,
    title: $localize`:@@bookCopy.edit.headline:Edit Book Copy`,
    data: {
      roles: [USER, ADMIN]
    }
  },
  {
    path: 'libraryEvents',
    component: LibraryEventListComponent,
    title: $localize`:@@libraryEvent.list.headline:Library Events`,
    data: {
      roles: [ADMIN]
    }
  },
  {
    path: 'libraryEvents/add',
    component: LibraryEventAddComponent,
    title: $localize`:@@libraryEvent.add.headline:Add Library Event`,
    data: {
      roles: [ADMIN]
    }
  },
  {
    path: 'libraryEvents/edit/:eventId',
    component: LibraryEventEditComponent,
    title: $localize`:@@libraryEvent.edit.headline:Edit Library Event`,
    data: {
      roles: [ADMIN]
    }
  },
  {
    path: 'login',
    component: AuthenticationComponent,
    title: $localize`:@@authentication.login.headline:Login`
  },
  {
    path: 'passwordReset/start',
    component: PasswordResetStartComponent,
    title: $localize`:@@passwordReset.start.headline:Start password reset`
  },
  {
    path: 'passwordReset/complete',
    component: PasswordResetCompleteComponent,
    title: $localize`:@@passwordReset.complete.headline:Complete password reset`
  },
  {
    path: 'register',
    component: RegistrationComponent,
    title: $localize`:@@registration.register.headline:Registration`
  },
  {
    path: 'error',
    component: ErrorComponent,
    title: $localize`:@@error.page.headline:Error`
  },
  {
    path: '**',
    component: ErrorComponent,
    title: $localize`:@@notFound.headline:Page not found`
  }
];

// add authentication check to all routes
for (const route of routes) {
  route.canActivate = [(route: ActivatedRouteSnapshot) => inject(AuthenticationService).checkAccessAllowed(route)];
}
