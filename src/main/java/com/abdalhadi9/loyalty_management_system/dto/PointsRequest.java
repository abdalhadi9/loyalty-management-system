package com.abdalhadi9.loyalty_management_system.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;


public record PointsRequest(@Positive(message = "Points must be greater than zero") int points,
                            @Size(max = 100 ,message = "Description must be at most 100") String description) {

}
