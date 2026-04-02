package com.fidzulu.account.dto.request;

import com.fidzulu.common.enums.AccountType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for creating/updating accounts. 
 * Contains fields that clients can set when making requests.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequestDTO {
    @NotNull private Integer accId;
    @NotNull private Integer userId;
    @NotNull private AccountType type;
    @NotNull private Integer regId;
    // Optional; if null, default to true in controller/service
    private Boolean active;
}