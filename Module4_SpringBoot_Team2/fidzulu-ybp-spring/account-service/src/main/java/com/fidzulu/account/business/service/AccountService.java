package com.fidzulu.account.business.service;

import com.fidzulu.account.dto.request.AccountRequestDTO;
import com.fidzulu.account.dto.response.AccountResponseDTO;
import com.fidzulu.common.enums.AccountType;

import java.util.List;

/**
 * Service interface for account-related operations.
 * Defines methods for creating accounts and retrieving account information.
 */
public interface AccountService {

    /**
     * Creates a new account in the system.
     * @param requestDTO The account data to create.
     * @return The created account as a response DTO.
     */
    AccountResponseDTO createAccount(AccountRequestDTO requestDTO);

    /**
     * Retrieves all accounts in the system.
     *
     * @return A list of all accounts, or an empty list if no accounts exist.
     */
    List<AccountResponseDTO> getAllAccounts();

    /**
     * Retrieves an account by its unique ID.
     *
     * @param accId The ID of the account to retrieve.
     * @return The Account if found, or an exception is thrown if not found.
     */
    AccountResponseDTO getAccountById(Integer accId);

    /**
     * Retrieves accounts by the user ID.
     *
     * @param userId The ID of the user whose accounts to retrieve.
     * @return A list of Accounts if found, or an empty list if not found.
     */
    List<AccountResponseDTO> getAccountsByUserId(Integer userId);

    /**
     * Retrieves an account by user ID and account type.
     * 
     * @param userId The ID of the user.
     * @param type The type of account to retrieve.
     * @return The Account if found, or an exception is thrown if not found.
     */
    AccountResponseDTO getAccountByUserIdAndType(Integer userId, AccountType type);

    /**
     * Updates the active status of an account by its ID.
     * @param accId The account ID.
     * @param active The new active status.
     */
    void updateAccountActiveStatus(Integer accId, Boolean active);
}
