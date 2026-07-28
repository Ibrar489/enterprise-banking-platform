package com.logicminers.banking.account.repository;

import com.logicminers.banking.account.entity.Account;
import com.logicminers.banking.account.enums.AccountStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;



import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AccountRepository extends JpaRepository<Account, UUID>,
        JpaSpecificationExecutor<Account> {

    Optional<Account> findByAccountNumber(String accountNumber);
    List<Account>  findByCustomerId(UUID customerId);
    Optional<Account> findByIban(String iban);
    Page<Account> findAll(Pageable pageable);




}