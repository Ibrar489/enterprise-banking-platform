package com.logicminers.banking.account.entity;

import com.logicminers.banking.account.enums.AccountStatus;
import com.logicminers.banking.account.enums.AccountType;
import com.logicminers.banking.account.enums.CurrencyCode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "accounts")
public class Account extends BaseEntity {

    /**
     * Bank Account Number
     * Example:
     * 100000000001
     */
    @Column(nullable = false, unique = true, length = 20)
    private String accountNumber;

    /**
     * International Bank Account Number
     * Example:
     * SA0380000000608010167519
     */
    @Column(nullable = false, unique = true, length = 34)
    private String iban;

    /**
     * User ID from Auth Service.
     *
     * We intentionally store only the UUID instead of creating
     * a JPA relationship because User belongs to another microservice.
     */
    @Column(nullable = false)
    private UUID customerId;

    /**
     * Current Account Balance.
     *
     * BigDecimal is used because financial applications require
     * exact precision.
     */
    @Builder.Default
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance = BigDecimal.ZERO;

    /**
     * Savings / Current / Salary / Business
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType accountType;

    /**
     * SAR / USD / EUR / GBP
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CurrencyCode currency;

    /**
     * ACTIVE / FROZEN / BLOCKED / CLOSED
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus status;

    @Version
    @Column(name="version")
    private Long version;
}