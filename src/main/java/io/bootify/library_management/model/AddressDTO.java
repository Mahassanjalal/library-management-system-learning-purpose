package io.bootify.library_management.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressDTO {
    private Integer addressId;
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private Integer userId;
}
