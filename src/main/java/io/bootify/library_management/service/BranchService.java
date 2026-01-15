package io.bootify.library_management.service;

import io.bootify.library_management.domain.Branch;
import io.bootify.library_management.events.BeforeDeleteBranch;
import io.bootify.library_management.model.BranchDTO;
import io.bootify.library_management.repos.BranchRepository;
import io.bootify.library_management.util.CustomCollectors;
import io.bootify.library_management.util.NotFoundException;
import java.util.List;
import java.util.Map;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class BranchService {

    private final BranchRepository branchRepository;
    private final ApplicationEventPublisher publisher;

    public BranchService(final BranchRepository branchRepository,
            final ApplicationEventPublisher publisher) {
        this.branchRepository = branchRepository;
        this.publisher = publisher;
    }

    public List<BranchDTO> findAll() {
        final List<Branch> branches = branchRepository.findAll(Sort.by("branchId"));
        return branches.stream()
                .map(branch -> mapToDTO(branch, new BranchDTO()))
                .toList();
    }

    public BranchDTO get(final Integer branchId) {
        return branchRepository.findById(branchId)
                .map(branch -> mapToDTO(branch, new BranchDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final BranchDTO branchDTO) {
        final Branch branch = new Branch();
        mapToEntity(branchDTO, branch);
        return branchRepository.save(branch).getBranchId();
    }

    public void update(final Integer branchId, final BranchDTO branchDTO) {
        final Branch branch = branchRepository.findById(branchId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(branchDTO, branch);
        branchRepository.save(branch);
    }

    public void delete(final Integer branchId) {
        final Branch branch = branchRepository.findById(branchId)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteBranch(branchId));
        branchRepository.delete(branch);
    }

    private BranchDTO mapToDTO(final Branch branch, final BranchDTO branchDTO) {
        branchDTO.setBranchId(branch.getBranchId());
        branchDTO.setBranchName(branch.getBranchName());
        branchDTO.setAddress(branch.getAddress());
        branchDTO.setPhoneNumber(branch.getPhoneNumber());
        branchDTO.setEmail(branch.getEmail());
        return branchDTO;
    }

    private Branch mapToEntity(final BranchDTO branchDTO, final Branch branch) {
        branch.setBranchName(branchDTO.getBranchName());
        branch.setAddress(branchDTO.getAddress());
        branch.setPhoneNumber(branchDTO.getPhoneNumber());
        branch.setEmail(branchDTO.getEmail());
        return branch;
    }

    public Map<Integer, String> getBranchValues() {
        return branchRepository.findAll(Sort.by("branchId"))
                .stream()
                .collect(CustomCollectors.toSortedMap(Branch::getBranchId, Branch::getBranchName));
    }

}
