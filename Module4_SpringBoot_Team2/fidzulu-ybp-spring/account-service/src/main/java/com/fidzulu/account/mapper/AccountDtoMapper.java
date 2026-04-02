package com.fidzulu.account.mapper;

import com.fidzulu.account.dto.request.AccountRequestDTO;
import com.fidzulu.account.dto.response.AccountResponseDTO;
import com.fidzulu.account.model.Account;

/**
 * Utility class for mapping between Account entities and DTOs.
 * Contains static methods to convert between Account and AccountRequestDTO/AccountResponseDTO.
 */
public class AccountDtoMapper {
    private AccountDtoMapper() {}

    /**
     * Converts an AccountRequestDTO to an Account entity.
     * @param dto the AccountRequestDTO to convert
     * @return the corresponding Account entity, or null if the input is null
     */
    public static Account toEntity(AccountRequestDTO dto) {
        if (dto == null) return null;
        Account account = new Account(
            dto.getAccId(),
            dto.getUserId(),
            // Map AccountType to TYPE_ID for database storage
            dto.getType(),
            dto.getRegId()
        );
        if (dto.getActive() != null) {
            account.setActive(dto.getActive());
        }
        return account;
    }

    /**
     * Converts an Account entity to an AccountResponseDTO.
     * @param account the Account entity to convert
     * @return the corresponding AccountResponseDTO, or null if the input is null
     */
    public static AccountResponseDTO toDto(Account account) {
        if (account == null) return null;
        return new AccountResponseDTO(
                account.getAccId(),
                account.getUserId(),
                account.getType(),
                account.getRegId(),
                account.getStartDate(),
                account.isActive()
        );
    }
}
