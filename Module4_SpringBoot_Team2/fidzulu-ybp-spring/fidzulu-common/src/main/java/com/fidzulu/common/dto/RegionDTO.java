package com.fidzulu.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Lightweight region reference shared between services via REST.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RegionDTO {
    private Integer id;
    private String name;
}
