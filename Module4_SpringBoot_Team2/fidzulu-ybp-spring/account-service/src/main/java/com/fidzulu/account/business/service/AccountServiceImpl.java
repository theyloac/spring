package com.fidzulu.account.business.service;

import com.fidzulu.account.dto.request.AccountRequestDTO;
import com.fidzulu.account.dto.response.AccountResponseDTO;
import com.fidzulu.account.mapper.AccountDtoMapper;
import com.fidzulu.account.mapper.AccountMapper;
import com.fidzulu.account.model.Account;
import com.fidzulu.common.enums.AccountType;
import com.fidzulu.common.exception.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of AccountService for account operations.
 * Delegates data access to AccountMapper (MyBatis).
 */
@Service
public class AccountServiceImpl implements AccountService {
    /**
     * MyBatis mapper for account data access.
     */
    private final AccountMapper accountMapper;

    /**
     * Constructor for dependency injection.
     * @param accountMapper the MyBatis mapper for accounts
     */
    @Autowired
    public AccountServiceImpl(AccountMapper accountMapper) {
        this.accountMapper = accountMapper;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AccountResponseDTO createAccount(AccountRequestDTO requestDTO) {
        Account account = AccountDtoMapper.toEntity(requestDTO);
        accountMapper.insertAccount(account);
        return AccountDtoMapper.toDto(account);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<AccountResponseDTO> getAllAccounts() {
        List<Account> accounts = accountMapper.getAllAccounts();
        return accounts == null ? List.of() : accounts.stream()
            .map(AccountDtoMapper::toDto)
            .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AccountResponseDTO getAccountById(Integer accId) {
        Account account = accountMapper.getAccountById(accId);
        if (account == null) {
            throw new EntityNotFoundException("Account with ID " + accId + " not found");
        }
        return AccountDtoMapper.toDto(account);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<AccountResponseDTO> getAccountsByUserId(Integer userId) {
        List<Account> accounts = accountMapper.getAccountsByUserId(userId);
        return accounts == null ? List.of() : accounts.stream()
            .map(AccountDtoMapper::toDto)
            .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public AccountResponseDTO getAccountByUserIdAndType(Integer userId, AccountType type) {
        // Map AccountType to TYPE_ID for database query
        int typeId = type.getCode();
        Account account = accountMapper.getAccountByUserIdAndType(userId, typeId);
        if (account == null) {
            throw new EntityNotFoundException("Account for user ID " + userId + " with type " + type + " not found");
        }
        return AccountDtoMapper.toDto(account);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateAccountActiveStatus(Integer accId, Boolean active) {
        Account account = accountMapper.getAccountById(accId);
        if (account == null) {
            throw new EntityNotFoundException("Account with ID " + accId + " not found");
        }
        accountMapper.updateAccountActiveStatus(accId, active);
    }
}
