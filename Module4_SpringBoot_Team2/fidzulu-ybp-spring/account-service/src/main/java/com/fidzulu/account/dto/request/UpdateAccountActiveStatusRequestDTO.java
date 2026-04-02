package com.fidzulu.account.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for updating the active status of an account.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAccountActiveStatusRequestDTO {
    @NotNull private Boolean active;
}