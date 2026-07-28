package com.logicminers.banking.auth.entity;

import com.logicminers.banking.auth.common.BaseEntity;
import com.logicminers.banking.auth.enums.AccountStatus;
import com.logicminers.banking.auth.enums.Role;
import jakarta.persistence.*;
import lombok.*;

import java.nio.file.FileStore;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true, length = 20)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus accountStatus;

    @Column(nullable = false)
    private boolean emailVerified;

    @Column(nullable = false)
    private Integer failedLoginAttempts;

    private LocalDateTime lastLogin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private String message;


}