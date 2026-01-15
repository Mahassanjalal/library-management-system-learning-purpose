package io.bootify.library_management.model;

import lombok.experimental.FieldNameConstants;


@FieldNameConstants(onlyExplicitlyIncluded = true)
public enum UserType {

    @FieldNameConstants.Include
    USER,
    @FieldNameConstants.Include
    ADMIN

}
