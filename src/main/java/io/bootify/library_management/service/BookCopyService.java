package io.bootify.library_management.service;

import io.bootify.library_management.domain.Book;
import io.bootify.library_management.domain.BookCopy;
import io.bootify.library_management.domain.Branch;
import io.bootify.library_management.events.BeforeDeleteBook;
import io.bootify.library_management.events.BeforeDeleteBranch;
import io.bootify.library_management.model.BookCopyDTO;
import io.bootify.library_management.repos.BookCopyRepository;
import io.bootify.library_management.repos.BookRepository;
import io.bootify.library_management.repos.BranchRepository;
import io.bootify.library_management.util.NotFoundException;
import io.bootify.library_management.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class BookCopyService {

    private final BookCopyRepository bookCopyRepository;
    private final BookRepository bookRepository;
    private final BranchRepository branchRepository;

    public BookCopyService(final BookCopyRepository bookCopyRepository,
            final BookRepository bookRepository, final BranchRepository branchRepository) {
        this.bookCopyRepository = bookCopyRepository;
        this.bookRepository = bookRepository;
        this.branchRepository = branchRepository;
    }

    public List<BookCopyDTO> findAll() {
        final List<BookCopy> bookCopies = bookCopyRepository.findAll(Sort.by("copyId"));
        return bookCopies.stream()
                .map(bookCopy -> mapToDTO(bookCopy, new BookCopyDTO()))
                .toList();
    }

    public BookCopyDTO get(final Integer copyId) {
        return bookCopyRepository.findById(copyId)
                .map(bookCopy -> mapToDTO(bookCopy, new BookCopyDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final BookCopyDTO bookCopyDTO) {
        final BookCopy bookCopy = new BookCopy();
        mapToEntity(bookCopyDTO, bookCopy);
        return bookCopyRepository.save(bookCopy).getCopyId();
    }

    public void update(final Integer copyId, final BookCopyDTO bookCopyDTO) {
        final BookCopy bookCopy = bookCopyRepository.findById(copyId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(bookCopyDTO, bookCopy);
        bookCopyRepository.save(bookCopy);
    }

    public void delete(final Integer copyId) {
        final BookCopy bookCopy = bookCopyRepository.findById(copyId)
                .orElseThrow(NotFoundException::new);
        bookCopyRepository.delete(bookCopy);
    }

    private BookCopyDTO mapToDTO(final BookCopy bookCopy, final BookCopyDTO bookCopyDTO) {
        bookCopyDTO.setCopyId(bookCopy.getCopyId());
        bookCopyDTO.setStatus(bookCopy.getStatus());
        bookCopyDTO.setBook(bookCopy.getBook() == null ? null : bookCopy.getBook().getBookId());
        bookCopyDTO.setBranch(bookCopy.getBranch() == null ? null : bookCopy.getBranch().getBranchId());
        return bookCopyDTO;
    }

    private BookCopy mapToEntity(final BookCopyDTO bookCopyDTO, final BookCopy bookCopy) {
        bookCopy.setStatus(bookCopyDTO.getStatus());
        final Book book = bookCopyDTO.getBook() == null ? null : bookRepository.findById(bookCopyDTO.getBook())
                .orElseThrow(() -> new NotFoundException("book not found"));
        bookCopy.setBook(book);
        final Branch branch = bookCopyDTO.getBranch() == null ? null : branchRepository.findById(bookCopyDTO.getBranch())
                .orElseThrow(() -> new NotFoundException("branch not found"));
        bookCopy.setBranch(branch);
        return bookCopy;
    }

    @EventListener(BeforeDeleteBook.class)
    public void on(final BeforeDeleteBook event) {
        final ReferencedException referencedException = new ReferencedException();
        final BookCopy bookBookCopy = bookCopyRepository.findFirstByBookBookId(event.getBookId());
        if (bookBookCopy != null) {
            referencedException.setKey("book.bookCopy.book.referenced");
            referencedException.addParam(bookBookCopy.getCopyId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteBranch.class)
    public void on(final BeforeDeleteBranch event) {
        final ReferencedException referencedException = new ReferencedException();
        final BookCopy branchBookCopy = bookCopyRepository.findFirstByBranchBranchId(event.getBranchId());
        if (branchBookCopy != null) {
            referencedException.setKey("branch.bookCopy.branch.referenced");
            referencedException.addParam(branchBookCopy.getCopyId());
            throw referencedException;
        }
    }

}
