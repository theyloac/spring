package com.fidzulu.account.controller;

import com.fidzulu.account.business.service.AccountService;
import com.fidzulu.account.dto.request.AccountRequestDTO;
import com.fidzulu.account.dto.response.AccountResponseDTO;
import com.fidzulu.common.enums.AccountType;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountService accountService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /api/accounts - success")
    void createAccount_success() throws Exception {
        AccountRequestDTO dto = new AccountRequestDTO(123, 2, AccountType.PERSONAL, 1, true);
        AccountResponseDTO responseDTO = new AccountResponseDTO();
        Mockito.when(accountService.createAccount(any(AccountRequestDTO.class))).thenReturn(responseDTO);
        mockMvc.perform(post("/api/accounts")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("POST /api/accounts - conflict")
    void createAccount_conflict() throws Exception {
        AccountRequestDTO dto = new AccountRequestDTO(123, 2, AccountType.PERSONAL, 1, true);
        Mockito.when(accountService.createAccount(any(AccountRequestDTO.class)))
            .thenThrow(new org.springframework.dao.DuplicateKeyException("Duplicate accId"));
        mockMvc.perform(post("/api/accounts")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isConflict())
            .andExpect(content().string("Account could not be created due to a data conflict."));
    }

    @Test
    @DisplayName("POST /api/accounts - validation error")
    void createAccount_validationError() throws Exception {
        AccountRequestDTO dto = new AccountRequestDTO(); // All fields null for validation error
        mockMvc.perform(post("/api/accounts")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isBadRequest())
            .andExpect(content().string("Invalid request: required fields are missing or invalid."));
    }

    @Test
    @DisplayName("POST /api/accounts - DuplicateKeyException handled")
    void createAccount_duplicateKeyException() throws Exception {
        AccountRequestDTO dto = new AccountRequestDTO(123, 2, AccountType.PERSONAL, 1, true);
        Mockito.when(accountService.createAccount(any(AccountRequestDTO.class))).thenThrow(new org.springframework.dao.DuplicateKeyException("Duplicate accId"));
        mockMvc.perform(post("/api/accounts")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isConflict())
            .andExpect(content().string("Account could not be created due to a data conflict."));
    }

    @Test
    @DisplayName("POST /api/accounts - DataIntegrityViolationException handled")
    void createAccount_dataIntegrityViolationException() throws Exception {
        AccountRequestDTO dto = new AccountRequestDTO(321, 2, AccountType.PERSONAL, 14242, true);
        Mockito.when(accountService.createAccount(any(AccountRequestDTO.class))).thenThrow(new org.springframework.dao.DataIntegrityViolationException("Other integrity error"));
        mockMvc.perform(post("/api/accounts")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(dto)))
            .andExpect(status().isBadRequest())
            .andExpect(content().string("Invalid input data"));
    }

    @Test
    @DisplayName("GET /api/accounts - success")
    void getAllAccounts_success() throws Exception {
        Mockito.when(accountService.getAllAccounts()).thenReturn(List.of());
        mockMvc.perform(get("/api/accounts"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(content().string("[]"));
    }

    @Test
    @DisplayName("GET /api/accounts/{id} - found")
    void getAccountById_found() throws Exception {
        AccountResponseDTO responseDTO = new AccountResponseDTO();
        Mockito.when(accountService.getAccountById(1)).thenReturn(responseDTO);
        mockMvc.perform(get("/api/accounts/1"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(content().string(objectMapper.writeValueAsString(responseDTO)));
    }

    @Test
    @DisplayName("GET /api/accounts/{id} - not found")
    void getAccountById_notFound() throws Exception {
        Mockito.when(accountService.getAccountById(1))
            .thenThrow(new com.fidzulu.common.exception.EntityNotFoundException("Account not found"));
        mockMvc.perform(get("/api/accounts/1"))
            .andExpect(status().isNotFound())
            .andExpect(content().string("Account not found"));
    }

    @Test
    @DisplayName("GET /api/accounts/user/{userId} - success")
    void getAccountsByUserId_success() throws Exception {
        Mockito.when(accountService.getAccountsByUserId(1)).thenReturn(List.of());
        mockMvc.perform(get("/api/accounts/user/1"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(content().string("[]"));
    }

    @Test
    @DisplayName("PATCH /api/accounts/{id}/active - success")
    void updateAccountActiveStatus_success() throws Exception {
    Mockito.doNothing().when(accountService).updateAccountActiveStatus(1, true);
    mockMvc.perform(patch("/api/accounts/1/active")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"active\":true}"))
        .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("PATCH /api/accounts/{id}/active - not found")
    void updateAccountActiveStatus_notFound() throws Exception {
    Mockito.doThrow(new com.fidzulu.common.exception.EntityNotFoundException("Account not found"))
        .when(accountService).updateAccountActiveStatus(1, false);
    mockMvc.perform(patch("/api/accounts/1/active")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"active\":false}"))
        .andExpect(status().isNotFound());
    }
}
