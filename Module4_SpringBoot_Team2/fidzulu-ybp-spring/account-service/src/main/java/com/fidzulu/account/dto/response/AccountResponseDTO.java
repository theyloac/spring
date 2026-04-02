package com.fidzulu.account.dto.response;

import com.fidzulu.common.enums.AccountType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO for returning account information to clients. 
 * Contains all fields of Account, but can be extended with additional info if needed.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponseDTO {
    @NotNull private Integer accId;
    @NotNull private Integer userId;
    @NotNull private AccountType type;
    @NotNull private Integer regId;
    @NotNull private LocalDate startDate;
    @NotNull private Boolean active;
}