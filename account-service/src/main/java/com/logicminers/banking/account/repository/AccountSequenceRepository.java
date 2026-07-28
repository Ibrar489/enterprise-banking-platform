package com.logicminers.banking.account.repository;

import com.logicminers.banking.account.entity.AccountSequence;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AccountSequenceRepository
        extends JpaRepository<AccountSequence, Long> {

    /**
     * Reads the single sequence row while applying
     * a database write lock.
     *
     * This prevents two users from generating
     * the same account number simultaneously.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM AccountSequence s WHERE s.id = 1")
    Optional<AccountSequence> findSequenceForUpdate();

}