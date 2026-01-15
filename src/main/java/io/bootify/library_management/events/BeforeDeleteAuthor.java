package io.bootify.library_management.events;

import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public class BeforeDeleteAuthor {

    private Integer authorId;

}
