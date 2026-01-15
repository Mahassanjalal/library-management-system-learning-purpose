package io.bootify.library_management.service;

import io.bootify.library_management.domain.Branch;
import io.bootify.library_management.domain.LibraryEvent;
import io.bootify.library_management.events.BeforeDeleteBranch;
import io.bootify.library_management.model.LibraryEventDTO;
import io.bootify.library_management.repos.BranchRepository;
import io.bootify.library_management.repos.LibraryEventRepository;
import io.bootify.library_management.util.NotFoundException;
import io.bootify.library_management.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class LibraryEventService {

    private final LibraryEventRepository libraryEventRepository;
    private final BranchRepository branchRepository;

    public LibraryEventService(final LibraryEventRepository libraryEventRepository,
            final BranchRepository branchRepository) {
        this.libraryEventRepository = libraryEventRepository;
        this.branchRepository = branchRepository;
    }

    public List<LibraryEventDTO> findAll() {
        final List<LibraryEvent> libraryEvents = libraryEventRepository.findAll(Sort.by("eventId"));
        return libraryEvents.stream()
                .map(libraryEvent -> mapToDTO(libraryEvent, new LibraryEventDTO()))
                .toList();
    }

    public LibraryEventDTO get(final Integer eventId) {
        return libraryEventRepository.findById(eventId)
                .map(libraryEvent -> mapToDTO(libraryEvent, new LibraryEventDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final LibraryEventDTO libraryEventDTO) {
        final LibraryEvent libraryEvent = new LibraryEvent();
        mapToEntity(libraryEventDTO, libraryEvent);
        return libraryEventRepository.save(libraryEvent).getEventId();
    }

    public void update(final Integer eventId, final LibraryEventDTO libraryEventDTO) {
        final LibraryEvent libraryEvent = libraryEventRepository.findById(eventId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(libraryEventDTO, libraryEvent);
        libraryEventRepository.save(libraryEvent);
    }

    public void delete(final Integer eventId) {
        final LibraryEvent libraryEvent = libraryEventRepository.findById(eventId)
                .orElseThrow(NotFoundException::new);
        libraryEventRepository.delete(libraryEvent);
    }

    private LibraryEventDTO mapToDTO(final LibraryEvent libraryEvent,
            final LibraryEventDTO libraryEventDTO) {
        libraryEventDTO.setEventId(libraryEvent.getEventId());
        libraryEventDTO.setEventName(libraryEvent.getEventName());
        libraryEventDTO.setEventDate(libraryEvent.getEventDate());
        libraryEventDTO.setDescription(libraryEvent.getDescription());
        libraryEventDTO.setBranch(libraryEvent.getBranch() == null ? null : libraryEvent.getBranch().getBranchId());
        return libraryEventDTO;
    }

    private LibraryEvent mapToEntity(final LibraryEventDTO libraryEventDTO,
            final LibraryEvent libraryEvent) {
        libraryEvent.setEventName(libraryEventDTO.getEventName());
        libraryEvent.setEventDate(libraryEventDTO.getEventDate());
        libraryEvent.setDescription(libraryEventDTO.getDescription());
        final Branch branch = libraryEventDTO.getBranch() == null ? null : branchRepository.findById(libraryEventDTO.getBranch())
                .orElseThrow(() -> new NotFoundException("branch not found"));
        libraryEvent.setBranch(branch);
        return libraryEvent;
    }

    @EventListener(BeforeDeleteBranch.class)
    public void on(final BeforeDeleteBranch event) {
        final ReferencedException referencedException = new ReferencedException();
        final LibraryEvent branchLibraryEvent = libraryEventRepository.findFirstByBranchBranchId(event.getBranchId());
        if (branchLibraryEvent != null) {
            referencedException.setKey("branch.libraryEvent.branch.referenced");
            referencedException.addParam(branchLibraryEvent.getEventId());
            throw referencedException;
        }
    }

}
