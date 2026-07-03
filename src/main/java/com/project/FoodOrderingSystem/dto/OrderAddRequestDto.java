package com.project.FoodOrderingSystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class OrderAddRequestDto {

    @NotNull(message = "Date cannot be null")
    private LocalDate orderDate;
    @NotNull(message = "Quantity cannot be null")
    @Positive(message = "Quantity should be more than 0!!")
    private Integer quantity;

}
