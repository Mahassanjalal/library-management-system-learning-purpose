package io.bootify.library_management.service;

import io.bootify.library_management.domain.Staff;
import io.bootify.library_management.domain.User;
import io.bootify.library_management.events.BeforeDeleteUser;
import io.bootify.library_management.model.StaffDTO;
import io.bootify.library_management.repos.StaffRepository;
import io.bootify.library_management.repos.UserRepository;
import io.bootify.library_management.util.NotFoundException;
import io.bootify.library_management.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class StaffService {

    private final StaffRepository staffRepository;
    private final UserRepository userRepository;

    public StaffService(final StaffRepository staffRepository,
            final UserRepository userRepository) {
        this.staffRepository = staffRepository;
        this.userRepository = userRepository;
    }

    public List<StaffDTO> findAll() {
        final List<Staff> staffs = staffRepository.findAll(Sort.by("staffId"));
        return staffs.stream()
                .map(staff -> mapToDTO(staff, new StaffDTO()))
                .toList();
    }

    public StaffDTO get(final Integer staffId) {
        return staffRepository.findById(staffId)
                .map(staff -> mapToDTO(staff, new StaffDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final StaffDTO staffDTO) {
        final Staff staff = new Staff();
        mapToEntity(staffDTO, staff);
        return staffRepository.save(staff).getStaffId();
    }

    public void update(final Integer staffId, final StaffDTO staffDTO) {
        final Staff staff = staffRepository.findById(staffId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(staffDTO, staff);
        staffRepository.save(staff);
    }

    public void delete(final Integer staffId) {
        final Staff staff = staffRepository.findById(staffId)
                .orElseThrow(NotFoundException::new);
        staffRepository.delete(staff);
    }

    private StaffDTO mapToDTO(final Staff staff, final StaffDTO staffDTO) {
        staffDTO.setStaffId(staff.getStaffId());
        staffDTO.setRole(staff.getRole());
        staffDTO.setEmploymentDate(staff.getEmploymentDate());
        staffDTO.setUser(staff.getUser() == null ? null : staff.getUser().getUserId());
        return staffDTO;
    }

    private Staff mapToEntity(final StaffDTO staffDTO, final Staff staff) {
        staff.setRole(staffDTO.getRole());
        staff.setEmploymentDate(staffDTO.getEmploymentDate());
        final User user = staffDTO.getUser() == null ? null : userRepository.findById(staffDTO.getUser())
                .orElseThrow(() -> new NotFoundException("user not found"));
        staff.setUser(user);
        return staff;
    }

    @EventListener(BeforeDeleteUser.class)
    public void on(final BeforeDeleteUser event) {
        final ReferencedException referencedException = new ReferencedException();
        final Staff userStaff = staffRepository.findFirstByUserUserId(event.getUserId());
        if (userStaff != null) {
            referencedException.setKey("user.staff.user.referenced");
            referencedException.addParam(userStaff.getStaffId());
            throw referencedException;
        }
    }

}
