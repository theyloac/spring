package com.fidzulu.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Lightweight account summary shared between services via REST.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AccountSummaryDTO {
    private Integer id;
    private Integer userId;
    private String type;
    private boolean active;
}
