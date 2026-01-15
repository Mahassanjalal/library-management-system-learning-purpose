package io.bootify.library_management.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class BookDTO {

    private Integer bookId;

    @NotNull
    @Size(max = 255)
    private String title;

    @NotNull
    @Size(max = 13)
    private String isbn;

    @NotNull
    @Size(max = 255)
    private String author;

    @Size(max = 255)
    private String publisher;

    private Integer yearOfPublication;

    private Integer numberOfCopies;

    private Integer availableCopies;

    @Size(max = 50)
    private String edition;

    @Size(max = 50)
    private String language;

    private String description;

    private Integer category;

    private List<Integer> bookAuthorAuthors;

    private List<Integer> bookCategoryCategories;

}
