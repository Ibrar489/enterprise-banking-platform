package com.logicminers.banking.account.controller;

import com.logicminers.banking.account.dto.request.*;
import com.logicminers.banking.account.dto.response.*;
import com.logicminers.banking.account.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Tag(
        name = "Account Management",
        description = "REST APIs for managing customer bank accounts."
)
public class AccountController {

    private final AccountService accountService;

    // ==========================================================
    // Create a New Account
    // ==========================================================

    @Operation(
            summary = "Create a New Bank Account",
            description = "Creates a new bank account for an existing customer."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Account created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "409", description = "Account already exists"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping
    public ResponseEntity<CreateAccountResponse> createAccount(
            @Valid @RequestBody CreateAccountRequest request) {

        CreateAccountResponse response =
                accountService.createAccount(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================================================
    // Get Account By Account Number
    //
    // Example:
    // GET /api/v1/accounts/number/100000000002
    // ==========================================================

    @Operation(
            summary = "Get Account By Account Number",
            description = "Returns account details using the business account number."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account found"),
            @ApiResponse(responseCode = "404", description = "Account not found")
    })
    @GetMapping("/number/{accountNumber}")
    public ResponseEntity<GetAccountResponse> getAccountByAccountNumber(
            @PathVariable String accountNumber) {

        GetAccountResponse response =
                accountService.getAccountByAccountNumber(accountNumber);

        return ResponseEntity.ok(response);
    }

    // ==========================================================
    // Get All Accounts By Customer
    //
    // Example:
    // GET /api/v1/accounts/customer/{customerId}
    // ==========================================================

    @Operation(
            summary = "Get All Accounts By Customer",
            description = "Returns all accounts belonging to a customer."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Accounts retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No accounts found")
    })
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<AccountResponse>> getAccountsByCustomerId(
            @PathVariable UUID customerId) {

        List<AccountResponse> response =
                accountService.findByCustomerId(customerId);

        return ResponseEntity.ok(response);
    }

    // ==========================================================
    // Get Account By Internal UUID
    //
    // Example:
    // GET /api/v1/accounts/a3bae650-5254-4fde-b7e6-6e7428f725c0
    // ==========================================================

    @Operation(
            summary = "Get Account By ID",
            description = "Returns a bank account using the internal database UUID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account found"),
            @ApiResponse(responseCode = "404", description = "Account not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccountById(
            @PathVariable UUID id) {

        AccountResponse response =
                accountService.getAccountById(id);

        return ResponseEntity.ok(response);
    }


    /**
     * ==========================================================
     * Update Account
     * ==========================================================
     *
     * Updates editable information of an existing bank account.
     *
     * Currently editable:
     * - Account Type
     * - Currency
     */
    @Operation(
            summary = "Update Account",
            description = "Updates account information using the account ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Account updated successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Account not found"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request"
            )
    })
    @PutMapping("/number/{accountNumber}")
    public ResponseEntity<UpdateAccountResponse> updateAccount(

            @PathVariable String accountNumber,

            @Valid
            @RequestBody UpdateAccountRequest request
    ) {

        UpdateAccountResponse response =
                accountService.updateAccount(
                        accountNumber,
                        request
                );

        return ResponseEntity.ok(response);
    }


    /**
     * ==========================================================
     * Freeze Account
     * ==========================================================
     *
     * Freezes a bank account.
     *
     * A frozen account cannot perform debit transactions
     * until it is unfrozen.
     */
    @Operation(
            summary = "Freeze Account",
            description = "Freezes a bank account using its account number."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Account frozen successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Account not found"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Account already frozen or cannot be frozen"
            )
    })
    @PatchMapping("/number/{accountNumber}/freeze")
    public ResponseEntity<AccountStatusResponse> freezeAccount(

            @PathVariable String accountNumber
    ) {

        AccountStatusResponse response =
                accountService.freezeAccount(accountNumber);

        return ResponseEntity.ok(response);
    }



    /**
     * ==========================================================
     * Unfreeze Account
     * ==========================================================
     *
     * Activates a previously frozen bank account.
     */
    @Operation(
            summary = "Unfreeze Account",
            description = "Changes a frozen account back to ACTIVE."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Account unfrozen successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Account not found"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Account is not frozen"
            )
    })
    @PatchMapping("/number/{accountNumber}/unfreeze")
    public ResponseEntity<AccountStatusResponse> unfreezeAccount(

            @PathVariable String accountNumber
    ) {

        AccountStatusResponse response =
                accountService.unfreezeAccount(accountNumber);

        return ResponseEntity.ok(response);
    }
    /**
     * ==========================================================
     * Block Account
     * ==========================================================
     *
     * Blocks a bank account.
     *
     * Blocked accounts cannot perform banking operations.
     */
    @Operation(
            summary = "Block Account",
            description = "Blocks an active account."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account blocked successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found"),
            @ApiResponse(responseCode = "409", description = "Invalid account state")
    })
    @PatchMapping("/number/{accountNumber}/block")
    public ResponseEntity<AccountStatusResponse> blockAccount(

            @PathVariable String accountNumber
    ) {

        AccountStatusResponse response =
                accountService.blockAccount(accountNumber);

        return ResponseEntity.ok(response);
    }
    /**
     * ==========================================================
     * Deposit Money
     * ==========================================================
     *
     * Deposits money into an ACTIVE bank account.
     *
     * Business Rules:
     * - Account must exist
     * - Account must be ACTIVE
     * - Deposit amount must be greater than zero
     */
    @Operation(
            summary = "Deposit Money",
            description = "Deposits money into a customer's bank account using the account number."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Amount deposited successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid deposit request"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Account not found"
            )
    })
    @PostMapping("/number/{accountNumber}/deposit")
    public ResponseEntity<DepositResponse> deposit(

            @PathVariable String accountNumber,

            @Valid
            @RequestBody DepositRequest request
    ) {

        DepositResponse response =
                accountService.deposit(accountNumber, request);

        return ResponseEntity.ok(response);
    }
    /**
     * ==========================================================
     * Withdraw Money
     * ==========================================================
     *
     * Withdraws money from an ACTIVE bank account.
     *
     * Business Rules:
     * - Account must exist.
     * - Account must be ACTIVE.
     * - Withdrawal amount must be greater than zero.
     * - Account must have sufficient balance.
     *
     * Example Endpoint:
     * PUT /api/v1/accounts/number/100000000002/withdraw
     */
    @Operation(
            summary = "Withdraw Money",
            description = "Withdraws money from an active bank account."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Withdrawal completed successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid withdrawal amount"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Account not found"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Insufficient balance"
            )
    })
    @PutMapping("/number/{accountNumber}/withdraw")
    public ResponseEntity<WithdrawResponse> withdraw(

            @PathVariable String accountNumber,

            @Valid
            @RequestBody WithdrawRequest request
    ) {

        // Call the service layer to perform the withdrawal
        WithdrawResponse response =
                accountService.withdraw(accountNumber, request);

        // Return HTTP 200 (OK) with the updated account information
        return ResponseEntity.ok(response);
    }

    /**
     * ==========================================================
     * Transfer Money
     * ==========================================================
     *
     * Transfers money from one account to another.
     *
     * Business Rules:
     * - Source account must exist
     * - Target account must exist
     * - Source and Target cannot be the same
     * - Both accounts must be ACTIVE
     * - Source account must have sufficient balance
     */
    @Operation(
            summary = "Transfer Money",
            description = "Transfers money from one bank account to another."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Transfer completed successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid transfer request"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Account not found"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Insufficient balance"
            )
    })
    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transfer(

            @Valid
            @RequestBody TransferRequest request
    ) {

        TransferResponse response =
                accountService.transfer(request);

        return ResponseEntity.ok(response);
    }

    /**
     * ==========================================================
     * Close Account
     * ==========================================================
     *
     * Closes a bank account permanently.
     *
     * Business Rules:
     * - Account must exist
     * - Account must not already be CLOSED
     * - Account balance must be ZERO
     *
     * Example:
     *
     * PUT /api/v1/accounts/number/100000000002/close
     *
     */
    @Operation(
            summary = "Close Account",
            description = "Closes a bank account after validating business rules."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Account closed successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Account balance is not zero or account already closed"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Account not found"
            )
    })
    @PutMapping("/number/{accountNumber}/close")
    public ResponseEntity<AccountStatusResponse> closeAccount(

            @PathVariable
            String accountNumber
    ) {

        AccountStatusResponse response =
                accountService.closeAccount(accountNumber);

        return ResponseEntity.ok(response);
    }


    /**
     * ==========================================================
     * Balance Inquiry
     * ==========================================================
     *
     * Returns only the current balance of an account.
     *
     * This endpoint is optimized for:
     * - Mobile Banking
     * - ATM
     * - Payment Gateway
     * - POS
     * - UPI / Instant Payments
     *
     * Example:
     *
     * GET /api/v1/accounts/number/100000000002/balance
     */
    @Operation(
            summary = "Balance Inquiry",
            description = "Returns the current balance and currency of a bank account."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Balance retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Account not found"
            )
    })
    @GetMapping("/number/{accountNumber}/balance")
    public ResponseEntity<BalanceInquiryResponse> getAccountBalance(

            @PathVariable
            String accountNumber
    ) {

        BalanceInquiryResponse response =
                accountService.getAccountBalance(accountNumber);

        return ResponseEntity.ok(response);
    }

    /**
     * ==========================================================
     * Get All Accounts (Paginated)
     * ==========================================================
     *
     * Returns bank accounts using pagination.
     *
     * Examples:
     *
     * GET /api/v1/accounts?page=0&size=10
     *
     * GET /api/v1/accounts?page=1&size=20
     *
     * GET /api/v1/accounts?page=0&size=10&sort=balance,desc
     *
     */
    @Operation(
            summary = "Get All Accounts",
            description = "Returns bank accounts using pagination."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Accounts retrieved successfully"
            )
    })
    @GetMapping
    public ResponseEntity<Page<AccountResponse>> getAllAccounts(

            Pageable pageable
    ) {

        Page<AccountResponse> response =
                accountService.getAllAccounts(pageable);

        return ResponseEntity.ok(response);
    }

    /**
     * ==========================================================
     * Search Accounts
     * ==========================================================
     *
     * Searches accounts dynamically using optional filters.
     *
     * Examples:
     *
     * GET /api/v1/accounts/search?page=0&size=10
     *
     * GET /api/v1/accounts/search?page=0&size=10&status=ACTIVE
     *
     * GET /api/v1/accounts/search?page=0&size=10&currency=SAR
     *
     * GET /api/v1/accounts/search?page=0&size=10&status=ACTIVE&currency=SAR
     *
     */
    @Operation(
            summary = "Search Accounts",
            description = "Searches accounts using optional filters with pagination."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Accounts retrieved successfully"
            )
    })
    @GetMapping("/search")
    public ResponseEntity<Page<AccountResponse>> searchAccounts(

            AccountSearchRequest request,

            Pageable pageable
    ) {

        Page<AccountResponse> response =
                accountService.searchAccounts(
                        request,
                        pageable
                );

        return ResponseEntity.ok(response);
    }



}