package io.bootify.library_management.domain;

import io.bootify.library_management.model.UserType;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;


@Entity
@Table(name = "App_Users")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class User {

    @Id
    @Column(nullable = false, updatable = false)
    @SequenceGenerator(
            name = "primary_sequence",
            sequenceName = "primary_sequence",
            allocationSize = 1,
            initialValue = 10000
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "primary_sequence"
    )
    private Integer userId;

    @Column(nullable = false, length = 50)
    private String firstName;

    @Column(nullable = false, length = 50)
    private String lastName;

    @Column(nullable = false, length = 100, unique = true)
    private String email;

    @Column(nullable = false, length = 100)
    private String password;

    @Column(length = 15)
    private String phoneNumber;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserType userType;

    @Column
    private LocalDate membershipDate;

    @Column(unique = true)
    private String externalId;

    @Column
    private String loginType;

    @Column(unique = true)
    private UUID resetUid;

    @Column
    private OffsetDateTime resetUidStart;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Address> userAddresses = new HashSet<>();

    @OneToMany(mappedBy = "user")
    private Set<Borrowing> userBorrowings = new HashSet<>();

    @OneToMany(mappedBy = "user")
    private Set<Reservation> userReservations = new HashSet<>();

    @OneToMany(mappedBy = "user")
    private Set<Fine> userFines = new HashSet<>();

    @OneToMany(mappedBy = "user")
    private Set<Staff> userStaffs = new HashSet<>();

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private OffsetDateTime dateCreated;

    @LastModifiedDate
    @Column(nullable = false)
    private OffsetDateTime lastUpdated;

}
