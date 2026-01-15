package io.bootify.library_management.service;

import io.bootify.library_management.domain.Author;
import io.bootify.library_management.domain.Book;
import io.bootify.library_management.domain.Category;
import io.bootify.library_management.events.BeforeDeleteAuthor;
import io.bootify.library_management.events.BeforeDeleteBook;
import io.bootify.library_management.events.BeforeDeleteCategory;
import io.bootify.library_management.model.BookDTO;
import io.bootify.library_management.repos.AuthorRepository;
import io.bootify.library_management.repos.BookRepository;
import io.bootify.library_management.repos.CategoryRepository;
import io.bootify.library_management.util.CustomCollectors;
import io.bootify.library_management.util.NotFoundException;
import io.bootify.library_management.util.ReferencedException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(rollbackFor = Exception.class)
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final AuthorRepository authorRepository;
    private final ApplicationEventPublisher publisher;

    public BookService(final BookRepository bookRepository,
            final CategoryRepository categoryRepository, final AuthorRepository authorRepository,
            final ApplicationEventPublisher publisher) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
        this.authorRepository = authorRepository;
        this.publisher = publisher;
    }

    public List<BookDTO> findAll() {
        final List<Book> books = bookRepository.findAll(Sort.by("bookId"));
        return books.stream()
                .map(book -> mapToDTO(book, new BookDTO()))
                .toList();
    }

    public BookDTO get(final Integer bookId) {
        return bookRepository.findById(bookId)
                .map(book -> mapToDTO(book, new BookDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final BookDTO bookDTO) {
        final Book book = new Book();
        mapToEntity(bookDTO, book);
        return bookRepository.save(book).getBookId();
    }

    public void update(final Integer bookId, final BookDTO bookDTO) {
        final Book book = bookRepository.findById(bookId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(bookDTO, book);
        bookRepository.save(book);
    }

    public void delete(final Integer bookId) {
        final Book book = bookRepository.findById(bookId)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteBook(bookId));
        bookRepository.delete(book);
    }

    private BookDTO mapToDTO(final Book book, final BookDTO bookDTO) {
        bookDTO.setBookId(book.getBookId());
        bookDTO.setTitle(book.getTitle());
        bookDTO.setIsbn(book.getIsbn());
        bookDTO.setAuthor(book.getAuthor());
        bookDTO.setPublisher(book.getPublisher());
        bookDTO.setYearOfPublication(book.getYearOfPublication());
        bookDTO.setNumberOfCopies(book.getNumberOfCopies());
        bookDTO.setAvailableCopies(book.getAvailableCopies());
        bookDTO.setEdition(book.getEdition());
        bookDTO.setLanguage(book.getLanguage());
        bookDTO.setDescription(book.getDescription());
        bookDTO.setCategory(book.getCategory() == null ? null : book.getCategory().getCategoryId());
        bookDTO.setBookAuthorAuthors(book.getBookAuthorAuthors().stream()
                .map(author -> author.getAuthorId())
                .toList());
        bookDTO.setBookCategoryCategories(book.getBookCategoryCategories().stream()
                .map(category -> category.getCategoryId())
                .toList());
        return bookDTO;
    }

    private Book mapToEntity(final BookDTO bookDTO, final Book book) {
        book.setTitle(bookDTO.getTitle());
        book.setIsbn(bookDTO.getIsbn());
        book.setAuthor(bookDTO.getAuthor());
        book.setPublisher(bookDTO.getPublisher());
        book.setYearOfPublication(bookDTO.getYearOfPublication());
        book.setNumberOfCopies(bookDTO.getNumberOfCopies());
        book.setAvailableCopies(bookDTO.getAvailableCopies());
        book.setEdition(bookDTO.getEdition());
        book.setLanguage(bookDTO.getLanguage());
        book.setDescription(bookDTO.getDescription());
        final Category category = bookDTO.getCategory() == null ? null : categoryRepository.findById(bookDTO.getCategory())
                .orElseThrow(() -> new NotFoundException("category not found"));
        book.setCategory(category);
        final List<Author> bookAuthorAuthors = authorRepository.findAllById(
                bookDTO.getBookAuthorAuthors() == null ? List.of() : bookDTO.getBookAuthorAuthors());
        if (bookAuthorAuthors.size() != (bookDTO.getBookAuthorAuthors() == null ? 0 : bookDTO.getBookAuthorAuthors().size())) {
            throw new NotFoundException("one of bookAuthorAuthors not found");
        }
        book.setBookAuthorAuthors(new HashSet<>(bookAuthorAuthors));
        final List<Category> bookCategoryCategories = categoryRepository.findAllById(
                bookDTO.getBookCategoryCategories() == null ? List.of() : bookDTO.getBookCategoryCategories());
        if (bookCategoryCategories.size() != (bookDTO.getBookCategoryCategories() == null ? 0 : bookDTO.getBookCategoryCategories().size())) {
            throw new NotFoundException("one of bookCategoryCategories not found");
        }
        book.setBookCategoryCategories(new HashSet<>(bookCategoryCategories));
        return book;
    }

    public Map<Integer, String> getBookValues() {
        return bookRepository.findAll(Sort.by("bookId"))
                .stream()
                .collect(CustomCollectors.toSortedMap(Book::getBookId, Book::getTitle));
    }

    @EventListener(BeforeDeleteCategory.class)
    public void on(final BeforeDeleteCategory event) {
        final ReferencedException referencedException = new ReferencedException();
        final Book categoryBook = bookRepository.findFirstByCategoryCategoryId(event.getCategoryId());
        if (categoryBook != null) {
            referencedException.setKey("category.book.category.referenced");
            referencedException.addParam(categoryBook.getBookId());
            throw referencedException;
        }
        bookRepository.findAllByBookCategoryCategoriesCategoryId(event.getCategoryId()).forEach(book ->
                book.getBookCategoryCategories().removeIf(category -> category.getCategoryId().equals(event.getCategoryId())));
    }

    @EventListener(BeforeDeleteAuthor.class)
    public void on(final BeforeDeleteAuthor event) {
        // remove many-to-many relations at owning side
        bookRepository.findAllByBookAuthorAuthorsAuthorId(event.getAuthorId()).forEach(book ->
                book.getBookAuthorAuthors().removeIf(author -> author.getAuthorId().equals(event.getAuthorId())));
    }

}
