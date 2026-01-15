package io.bootify.library_management.service;

import io.bootify.library_management.domain.Author;
import io.bootify.library_management.events.BeforeDeleteAuthor;
import io.bootify.library_management.model.AuthorDTO;
import io.bootify.library_management.repos.AuthorRepository;
import io.bootify.library_management.util.CustomCollectors;
import io.bootify.library_management.util.NotFoundException;
import java.util.List;
import java.util.Map;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(rollbackFor = Exception.class)
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final ApplicationEventPublisher publisher;

    public AuthorService(final AuthorRepository authorRepository,
            final ApplicationEventPublisher publisher) {
        this.authorRepository = authorRepository;
        this.publisher = publisher;
    }

    public List<AuthorDTO> findAll() {
        final List<Author> authors = authorRepository.findAll(Sort.by("authorId"));
        return authors.stream()
                .map(author -> mapToDTO(author, new AuthorDTO()))
                .toList();
    }

    public AuthorDTO get(final Integer authorId) {
        return authorRepository.findById(authorId)
                .map(author -> mapToDTO(author, new AuthorDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final AuthorDTO authorDTO) {
        final Author author = new Author();
        mapToEntity(authorDTO, author);
        return authorRepository.save(author).getAuthorId();
    }

    public void update(final Integer authorId, final AuthorDTO authorDTO) {
        final Author author = authorRepository.findById(authorId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(authorDTO, author);
        authorRepository.save(author);
    }

    public void delete(final Integer authorId) {
        final Author author = authorRepository.findById(authorId)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteAuthor(authorId));
        authorRepository.delete(author);
    }

    private AuthorDTO mapToDTO(final Author author, final AuthorDTO authorDTO) {
        authorDTO.setAuthorId(author.getAuthorId());
        authorDTO.setName(author.getName());
        return authorDTO;
    }

    private Author mapToEntity(final AuthorDTO authorDTO, final Author author) {
        author.setName(authorDTO.getName());
        return author;
    }

    public Map<Integer, String> getAuthorValues() {
        return authorRepository.findAll(Sort.by("authorId"))
                .stream()
                .collect(CustomCollectors.toSortedMap(Author::getAuthorId, Author::getName));
    }

}
