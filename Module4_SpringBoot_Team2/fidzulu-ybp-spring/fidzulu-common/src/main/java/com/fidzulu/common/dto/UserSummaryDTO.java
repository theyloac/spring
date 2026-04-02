package com.fidzulu.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Lightweight user summary shared between services via REST.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserSummaryDTO {
    private Integer id;
    private String username;
    private String email;
    private String role;
}
