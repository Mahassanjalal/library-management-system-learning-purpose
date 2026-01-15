package io.bootify.library_management.service;

import io.bootify.library_management.domain.Borrowing;
import io.bootify.library_management.domain.Fine;
import io.bootify.library_management.domain.User;
import io.bootify.library_management.events.BeforeDeleteBorrowing;
import io.bootify.library_management.events.BeforeDeleteUser;
import io.bootify.library_management.model.FineDTO;
import io.bootify.library_management.repos.BorrowingRepository;
import io.bootify.library_management.repos.FineRepository;
import io.bootify.library_management.repos.UserRepository;
import io.bootify.library_management.util.NotFoundException;
import io.bootify.library_management.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class FineService {

    private final FineRepository fineRepository;
    private final UserRepository userRepository;
    private final BorrowingRepository borrowingRepository;

    public FineService(final FineRepository fineRepository, final UserRepository userRepository,
            final BorrowingRepository borrowingRepository) {
        this.fineRepository = fineRepository;
        this.userRepository = userRepository;
        this.borrowingRepository = borrowingRepository;
    }

    public List<FineDTO> findAll() {
        final List<Fine> fines = fineRepository.findAll(Sort.by("fineId"));
        return fines.stream()
                .map(fine -> mapToDTO(fine, new FineDTO()))
                .toList();
    }

    public FineDTO get(final Integer fineId) {
        return fineRepository.findById(fineId)
                .map(fine -> mapToDTO(fine, new FineDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final FineDTO fineDTO) {
        final Fine fine = new Fine();
        mapToEntity(fineDTO, fine);
        return fineRepository.save(fine).getFineId();
    }

    public void update(final Integer fineId, final FineDTO fineDTO) {
        final Fine fine = fineRepository.findById(fineId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(fineDTO, fine);
        fineRepository.save(fine);
    }

    public void delete(final Integer fineId) {
        final Fine fine = fineRepository.findById(fineId)
                .orElseThrow(NotFoundException::new);
        fineRepository.delete(fine);
    }

    private FineDTO mapToDTO(final Fine fine, final FineDTO fineDTO) {
        fineDTO.setFineId(fine.getFineId());
        fineDTO.setFineAmount(fine.getFineAmount());
        fineDTO.setFineDate(fine.getFineDate());
        fineDTO.setPaymentStatus(fine.getPaymentStatus());
        fineDTO.setUser(fine.getUser() == null ? null : fine.getUser().getUserId());
        fineDTO.setBorrowing(fine.getBorrowing() == null ? null : fine.getBorrowing().getBorrowingId());
        return fineDTO;
    }

    private Fine mapToEntity(final FineDTO fineDTO, final Fine fine) {
        fine.setFineAmount(fineDTO.getFineAmount());
        fine.setFineDate(fineDTO.getFineDate());
        fine.setPaymentStatus(fineDTO.getPaymentStatus());
        final User user = fineDTO.getUser() == null ? null : userRepository.findById(fineDTO.getUser())
                .orElseThrow(() -> new NotFoundException("user not found"));
        fine.setUser(user);
        final Borrowing borrowing = fineDTO.getBorrowing() == null ? null : borrowingRepository.findById(fineDTO.getBorrowing())
                .orElseThrow(() -> new NotFoundException("borrowing not found"));
        fine.setBorrowing(borrowing);
        return fine;
    }

    @EventListener(BeforeDeleteUser.class)
    public void on(final BeforeDeleteUser event) {
        final ReferencedException referencedException = new ReferencedException();
        final Fine userFine = fineRepository.findFirstByUserUserId(event.getUserId());
        if (userFine != null) {
            referencedException.setKey("user.fine.user.referenced");
            referencedException.addParam(userFine.getFineId());
            throw referencedException;
        }
    }

    @EventListener(BeforeDeleteBorrowing.class)
    public void on(final BeforeDeleteBorrowing event) {
        final ReferencedException referencedException = new ReferencedException();
        final Fine borrowingFine = fineRepository.findFirstByBorrowingBorrowingId(event.getBorrowingId());
        if (borrowingFine != null) {
            referencedException.setKey("borrowing.fine.borrowing.referenced");
            referencedException.addParam(borrowingFine.getFineId());
            throw referencedException;
        }
    }

}
