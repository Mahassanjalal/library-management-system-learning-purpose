package io.bootify.library_management.service;

import io.bootify.library_management.domain.Book;
import io.bootify.library_management.domain.Borrowing;
import io.bootify.library_management.domain.User;
import io.bootify.library_management.events.BeforeDeleteBook;
import io.bootify.library_management.events.BeforeDeleteBorrowing;
import io.bootify.library_management.events.BeforeDeleteUser;
import io.bootify.library_management.model.BorrowingDTO;
import io.bootify.library_management.repos.BookRepository;
import io.bootify.library_management.repos.BorrowingRepository;
import io.bootify.library_management.repos.UserRepository;
import io.bootify.library_management.util.CustomCollectors;
import io.bootify.library_management.util.NotFoundException;
import io.bootify.library_management.util.ReferencedException;
import java.util.List;
import java.util.Map;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class BorrowingService {

    private final BorrowingRepository borrowingRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final ApplicationEventPublisher publisher;

    public BorrowingService(final BorrowingRepository borrowingRepository,
            final UserRepository userRepository, final BookRepository bookRepository,
            final ApplicationEventPublisher publisher) {
        this.borrowingRepository = borrowingRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.publisher = publisher;
    }

    public List<BorrowingDTO> findAll() {
        final List<Borrowing> borrowings = borrowingRepository.findAll(Sort.by("borrowingId"));
        return borrowings.stream()
                .map(borrowing -> mapToDTO(borrowing, new BorrowingDTO()))
                .toList();
    }

    public BorrowingDTO get(final Integer borrowingId) {
        return borrowingRepository.findById(borrowingId)
                .map(borrowing -> mapToDTO(borrowing, new BorrowingDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final BorrowingDTO borrowingDTO) {
        final Borrowing borrowing = new Borrowing();
        mapToEntity(borrowingDTO, borrowing);
        return borrowingRepository.save(borrowing).getBorrowingId();
    }

    public void update(final Integer borrowingId, final BorrowingDTO borrowingDTO) {
        final Borrowing borrowing = borrowingRepository.findById(borrowingId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(borrowingDTO, borrowing);
        borrowingRepository.save(borrowing);
    }

    public void delete(final Integer borrowingId) {
        final Borrowing borrowing = borrowingRepository.findById(borrowingId)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteBorrowing(borrowingId));
        borrowingRepository.delete(borrowing);
    }

    private BorrowingDTO mapToDTO(final Borrowing borrowing, final BorrowingDTO borrowingDTO) {
        borrowingDTO.setBorrowingId(borrowing.getBorrowingId());
        borrowingDTO.setBorrowDate(borrowing.getBorrowDate());
        borrowingDTO.setDueDate(borrowing.getDueDate());
        borrowingDTO.setReturnDate(borrowing.getReturnDate());
        borrowingDTO.setStatus(borrowing.getStatus());
        borrowingDTO.setUser(borrowing.getUser() == null ? null : borrowing.getUser().getUserId());
        borrowingDTO.setBook(borrowing.getBook() == null ? null : borrowing.getBook().getBookId());
        return borrowingDTO;
    }

    private Borrowing mapToEntity(final BorrowingDTO borrowingDTO, final Borrowing borrowing) {
        borrowing.setBorrowDate(borrowingDTO.getBorrowDate());
        borrowing.setDueDate(borrowingDTO.getDueDate());
        borrowing.setReturnDate(borrowingDTO.getReturnDate());
        borrowing.setStatus(borrowingDTO.getStatus());
        final User user = borrowingDTO.getUser() == null ? null : userRepository.findById(borrowingDTO.getUser())
                .orElseThrow(() -> new NotFoundException("user not found"));
        borrowing.setUser(user);
        final Book book = borrowingDTO.getBook() == null ? null : bookRepository.findById(borrowingDTO.getBook())
                .orElseThrow(() -> new NotFoundException("book not found"));
        borrowing.setBook(book);
        return borrowing;
    }

    public Map<Integer, Integer> getBorrowingValues() {
        return borrowingRepository.findAll(Sort.by("borrowingId"))
                .stream()
                .collect(CustomCollectors.toSortedMap(Borrowing::getBorrowingId, Borrowing::getBorrowingId));
    }

    @EventListener(BeforeDeleteUser.class)
    public void on(final BeforeDeleteUser event) {
        final ReferencedException referencedException = new ReferencedException();
        final Borrowing userBorrowing = borrowingRepository.findFirstByUserUserId(event.getUserId());
        if (userBorrowing != null) {
            referencedException.setKey("user.borrowing.user.referenced");
            referencedException.addParam(userBorrowing.getBorrowingId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteBook.class)
    public void on(final BeforeDeleteBook event) {
        final ReferencedException referencedException = new ReferencedException();
        final Borrowing bookBorrowing = borrowingRepository.findFirstByBookBookId(event.getBookId());
        if (bookBorrowing != null) {
            referencedException.setKey("book.borrowing.book.referenced");
            referencedException.addParam(bookBorrowing.getBorrowingId());
            throw referencedException;
        }
    }

}
