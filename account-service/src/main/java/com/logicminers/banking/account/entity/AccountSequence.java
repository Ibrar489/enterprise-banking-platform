package com.logicminers.banking.account.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "account_sequence")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountSequence {

    @Id
    private Long id;

    @Column(name = "next_account_number", nullable = false)
    private Long nextAccountNumber;

}