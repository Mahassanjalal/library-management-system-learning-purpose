package io.bootify.library_management.repos;

import io.bootify.library_management.domain.Book;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BookRepository extends JpaRepository<Book, Integer> {

    Book findFirstByCategoryCategoryId(Integer categoryId);

    List<Book> findAllByBookAuthorAuthorsAuthorId(Integer authorId);

    List<Book> findAllByBookCategoryCategoriesCategoryId(Integer categoryId);

}
