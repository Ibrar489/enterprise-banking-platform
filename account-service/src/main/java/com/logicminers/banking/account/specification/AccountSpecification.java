package com.logicminers.banking.account.specification;

import com.logicminers.banking.account.dto.request.AccountSearchRequest;
import com.logicminers.banking.account.entity.Account;
import org.springframework.data.jpa.domain.Specification;

public class AccountSpecification {

    private AccountSpecification() {
    }

    /**
     * ==========================================================
     * Build Dynamic Account Search Specification
     * ==========================================================
     */
    public static Specification<Account> search(
            AccountSearchRequest request
    ) {

        Specification<Account> specification = (root, query, builder) -> builder.conjunction();
        // --------------------------------------------------
        // Filter by Status
        // --------------------------------------------------

        if (request.getStatus() != null) {

            specification =
                    specification.and(
                            (root, query, builder) ->
                                    builder.equal(
                                            root.get("status"),
                                            request.getStatus()
                                    )
                    );
        }

        // --------------------------------------------------
        // Filter by Account Type
        // --------------------------------------------------

        if (request.getAccountType() != null) {

            specification =
                    specification.and(
                            (root, query, builder) ->
                                    builder.equal(
                                            root.get("accountType"),
                                            request.getAccountType()
                                    )
                    );
        }

        // --------------------------------------------------
        // Filter by Currency
        // --------------------------------------------------

        if (request.getCurrency() != null) {

            specification =
                    specification.and(
                            (root, query, builder) ->
                                    builder.equal(
                                            root.get("currency"),
                                            request.getCurrency()
                                    )
                    );
        }

        return specification;
    }

}