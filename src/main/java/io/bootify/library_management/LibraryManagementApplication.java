package io.bootify.library_management;

import io.bootify.library_management.model.AddressDTO;
import io.bootify.library_management.model.UserDTO;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Set;


@SpringBootApplication
public class LibraryManagementApplication implements org.springframework.boot.CommandLineRunner {

    private final UserService userService;

    public LibraryManagementApplication(UserService userService) {
        this.userService = userService;
    }

    public static void main(final String[] args) {
        SpringApplication.run(LibraryManagementApplication.class, args);
    }

    @Override
    public void run(final String... args) throws Exception {

        if(userService.findAll().size() > 0) {
            return;
        }

        AddressDTO addressDTO = new AddressDTO();
        addressDTO.setStreet("4138 Spruce Street");
        addressDTO.setCity("Riyadh");
        addressDTO.setState("Riyadh");
        addressDTO.setZipCode("12345");

        UserDTO userDTO = new UserDTO();
        userDTO.setFirstName("Hassan");
        userDTO.setLastName("Khan");
        userDTO.setEmail("hassankhan@gmail.com");
        userDTO.setPassword("password");
        userDTO.setPhoneNumber("1234567890");
        userDTO.setUserType(UserType.ADMIN);
        userDTO.setUserAddresses(Set.of(addressDTO));
        userService.create(userDTO);

        UserDTO userDTO2 = new UserDTO();
        userDTO2.setFirstName("Asad");
        userDTO2.setLastName("Khan");
        userDTO2.setEmail("asadkhan@gmail.com");
        userDTO2.setPassword("password");
        userDTO2.setPhoneNumber("1234567890");
        userDTO2.setUserType(UserType.USER);
        userDTO2.setUserAddresses(Set.of(addressDTO));
        userService.create(userDTO2);
    }
}
