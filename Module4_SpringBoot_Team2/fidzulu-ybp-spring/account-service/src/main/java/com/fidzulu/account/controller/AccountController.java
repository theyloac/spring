package com.fidzulu.account.controller;

import com.fidzulu.account.business.service.AccountService;
import com.fidzulu.account.dto.response.AccountResponseDTO;
import com.fidzulu.account.dto.request.AccountRequestDTO;
import com.fidzulu.account.dto.request.UpdateAccountActiveStatusRequestDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/accounts")
@Tag(name = "Accounts", description = "Account management APIs")
public class AccountController {
    private final AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /**
     * Creates a new account.
     * @param requestDTO The account data to create.
     * @return A ResponseEntity with status 201 Created if successful.
     */
    @Operation(summary = "Create account", description = "Creates a new account.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Account created successfully"),
        @ApiResponse(responseCode = "400", description = "Returned if required fields are missing, or if userId or regId are invalid, or if input data is otherwise invalid."),
        @ApiResponse(responseCode = "409", description = "Returned if an account with the same userId and type already exists, or if a unique constraint (such as accId) is violated.")
    })
    @PostMapping
    public ResponseEntity<AccountResponseDTO> createAccount(@Valid @RequestBody AccountRequestDTO requestDTO) {
        AccountResponseDTO account = accountService.createAccount(requestDTO);
        return ResponseEntity.status(201).body(account);
    }

    /**
     * Retrieves all accounts.
     * @return A ResponseEntity containing a list of all accounts if found, or an empty list if no accounts exist.
     */
    @Operation(summary = "Get all accounts", description = "Retrieves all accounts.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Accounts found (empty array if none)")
    })
    @GetMapping
    public ResponseEntity<List<AccountResponseDTO>> getAllAccounts() {
        List<AccountResponseDTO> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }

    /**
     * Retrieves an account by its ID.
     * @param id The ID of the account to retrieve.
     * @return A ResponseEntity containing the Account if found, or a 404 Not Found status if not found.
     */
    @Operation(summary = "Get account by ID", description = "Retrieves an account by its ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Account found"),
        @ApiResponse(responseCode = "404", description = "Account not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> getAccountById(@PathVariable("id") Integer id) {
        AccountResponseDTO account = accountService.getAccountById(id);
        return ResponseEntity.status(200).body(account);
    }

    /**
     * Retrieves accounts by user ID.
     * @param userId The ID of the user whose accounts to retrieve.
     * @return A ResponseEntity containing a list of Accounts if found, or an empty list if no accounts exist.
     */
    @Operation(summary = "Get accounts by user ID", description = "Retrieves accounts by user ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Accounts found for user. If no accounts exist for the given userId (including if the userId is invalid), an empty array is returned.")
    })
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AccountResponseDTO>> getAccountsByUserId(@PathVariable("userId") Integer userId) {
        List<AccountResponseDTO> accounts = accountService.getAccountsByUserId(userId);
        return ResponseEntity.ok(accounts);
    }

    /**
     * Updates the active status of an account by its ID.
     * @param id The ID of the account to update.
     * @param requestDTO The request body containing the new active status.
     * @return A ResponseEntity with status 204 No Content if successful.
     */
    @Operation(summary = "Update account active status", description = "Updates the active status of an account by its ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Account active status updated successfully"),
        @ApiResponse(responseCode = "404", description = "Account not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PatchMapping("/{id}/active")
    public ResponseEntity<Void> updateAccountActiveStatus(
            @PathVariable("id") Integer id,
            @Valid @RequestBody UpdateAccountActiveStatusRequestDTO requestDTO) {
        accountService.updateAccountActiveStatus(id, requestDTO.getActive());
        return ResponseEntity.noContent().build();
    }
}
