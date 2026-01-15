package io.bootify.library_management.service;

import io.bootify.library_management.domain.Address;
import io.bootify.library_management.domain.User;
import io.bootify.library_management.events.BeforeDeleteUser;
import io.bootify.library_management.model.AddressDTO;
import io.bootify.library_management.model.UserDTO;
import io.bootify.library_management.repos.UserRepository;
import io.bootify.library_management.util.CustomCollectors;
import io.bootify.library_management.util.NotFoundException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final ApplicationEventPublisher publisher;
    private final PasswordEncoder passwordEncoder;

    public UserService(final UserRepository userRepository,
            final ApplicationEventPublisher publisher, final PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.publisher = publisher;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserDTO> findAll() {
        final List<User> users = userRepository.findAll(Sort.by("userId"));
        return users.stream()
                .map(user -> mapToDTO(user, new UserDTO()))
                .toList();
    }

    public UserDTO get(final Integer userId) {
        return userRepository.findById(userId)
                .map(user -> mapToDTO(user, new UserDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final UserDTO userDTO) {
        final User user = new User();
        mapToEntity(userDTO, user);
        return userRepository.save(user).getUserId();
    }

    public void update(final Integer userId, final UserDTO userDTO) {
        final User user = userRepository.findById(userId)
                .orElseThrow(NotFoundException::new);
        if(user.getUserAddresses() != null || userDTO.getUserAddresses() != null) {
            Map<Integer, Address> existingAddresses = user.getUserAddresses().stream().collect(Collectors.toMap(Address::getAddressId, address -> address));
            Set<Address> updatedAddresses = userDTO.getUserAddresses().stream().map(addressDTO -> {
                if(addressDTO.getAddressId() == null) {
                    Address address = new Address();
                    address.setStreet(addressDTO.getStreet());
                    address.setCity(addressDTO.getCity());
                    address.setState(addressDTO.getState());
                    address.setZipCode(addressDTO.getZipCode());
                    address.setUser(user);
                    return address;
                } else {
                    Address address = existingAddresses.get(addressDTO.getAddressId());
                    if(address == null) {
                        throw new NotFoundException("address id {" + addressDTO.getAddressId() + "} not found for userId: " + userId);
                    }
                    address.setStreet(addressDTO.getStreet());
                    address.setCity(addressDTO.getCity());
                    address.setState(addressDTO.getState());
                    address.setZipCode(addressDTO.getZipCode());
                    return address;
                }
            }).collect(Collectors.toSet());
            user.setUserAddresses(updatedAddresses);
        }
        mapToEntity(userDTO, user);
        userRepository.save(user);
    }

    public void delete(final Integer userId) {
        final User user = userRepository.findById(userId)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeleteUser(userId));
        userRepository.delete(user);
    }

    private UserDTO mapToDTO(final User user, final UserDTO userDTO) {
        userDTO.setUserId(user.getUserId());
        userDTO.setFirstName(user.getFirstName());
        userDTO.setLastName(user.getLastName());
        userDTO.setEmail(user.getEmail());
        userDTO.setPhoneNumber(user.getPhoneNumber());
        if(user.getUserAddresses() == null) {
            userDTO.setUserAddresses(user.getUserAddresses().stream().map(address -> {
                AddressDTO addressDTO = new AddressDTO();
                addressDTO.setAddressId(address.getAddressId());
                addressDTO.setStreet(address.getStreet());
                addressDTO.setCity(address.getCity());
                addressDTO.setState(address.getState());
                addressDTO.setZipCode(address.getZipCode());
                addressDTO.setUserId(user.getUserId());
                return addressDTO;
            }).collect(Collectors.toSet()));
        }
        userDTO.setUserType(user.getUserType());
        userDTO.setMembershipDate(user.getMembershipDate());
        userDTO.setExternalId(user.getExternalId());
        userDTO.setLoginType(user.getLoginType());
        userDTO.setResetUid(user.getResetUid());
        userDTO.setResetUidStart(user.getResetUidStart());
        return userDTO;
    }

    private User mapToEntity(final UserDTO userDTO, final User user) {
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setPhoneNumber(userDTO.getPhoneNumber());
        user.setUserType(userDTO.getUserType());
        user.setMembershipDate(userDTO.getMembershipDate());
        user.setExternalId(userDTO.getExternalId());
        user.setLoginType(userDTO.getLoginType());
        user.setResetUid(userDTO.getResetUid());
        user.setResetUidStart(userDTO.getResetUidStart());

        if(userDTO.getUserAddresses() != null) {
            user.setUserAddresses(userDTO.getUserAddresses().stream().map(address -> {
                Address addressEntity = new Address();
                addressEntity.setAddressId(address.getAddressId());
                addressEntity.setStreet(address.getStreet());
                addressEntity.setCity(address.getCity());
                addressEntity.setState(address.getState());
                addressEntity.setZipCode(address.getZipCode());
                addressEntity.setUser(user);
                return addressEntity;
            }).collect(Collectors.toSet()));
        }
        return user;
    }

    public boolean externalIdExists(final String externalId) {
        return userRepository.existsByExternalIdIgnoreCase(externalId);
    }

    public boolean resetUidExists(final UUID resetUid) {
        return userRepository.existsByResetUid(resetUid);
    }

    public Map<Integer, String> getUserValues() {
        return userRepository.findAll(Sort.by("userId"))
                .stream()
                .collect(CustomCollectors.toSortedMap(User::getUserId, User::getFirstName));
    }

}
