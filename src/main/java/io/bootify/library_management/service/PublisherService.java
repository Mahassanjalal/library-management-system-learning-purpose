package io.bootify.library_management.service;

import io.bootify.library_management.domain.Publisher;
import io.bootify.library_management.model.PublisherDTO;
import io.bootify.library_management.repos.PublisherRepository;
import io.bootify.library_management.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class PublisherService {

    private final PublisherRepository publisherRepository;

    public PublisherService(final PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    public List<PublisherDTO> findAll() {
        final List<Publisher> publishers = publisherRepository.findAll(Sort.by("publisherId"));
        return publishers.stream()
                .map(publisher -> mapToDTO(publisher, new PublisherDTO()))
                .toList();
    }

    public PublisherDTO get(final Integer publisherId) {
        return publisherRepository.findById(publisherId)
                .map(publisher -> mapToDTO(publisher, new PublisherDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final PublisherDTO publisherDTO) {
        final Publisher publisher = new Publisher();
        mapToEntity(publisherDTO, publisher);
        return publisherRepository.save(publisher).getPublisherId();
    }

    public void update(final Integer publisherId, final PublisherDTO publisherDTO) {
        final Publisher publisher = publisherRepository.findById(publisherId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(publisherDTO, publisher);
        publisherRepository.save(publisher);
    }

    public void delete(final Integer publisherId) {
        final Publisher publisher = publisherRepository.findById(publisherId)
                .orElseThrow(NotFoundException::new);
        publisherRepository.delete(publisher);
    }

    private PublisherDTO mapToDTO(final Publisher publisher, final PublisherDTO publisherDTO) {
        publisherDTO.setPublisherId(publisher.getPublisherId());
        publisherDTO.setName(publisher.getName());
        publisherDTO.setAddress(publisher.getAddress());
        publisherDTO.setPhone(publisher.getPhone());
        publisherDTO.setEmail(publisher.getEmail());
        return publisherDTO;
    }

    private Publisher mapToEntity(final PublisherDTO publisherDTO, final Publisher publisher) {
        publisher.setName(publisherDTO.getName());
        publisher.setAddress(publisherDTO.getAddress());
        publisher.setPhone(publisherDTO.getPhone());
        publisher.setEmail(publisherDTO.getEmail());
        return publisher;
    }

}
