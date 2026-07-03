package com.project.FoodOrderingSystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class OrderUpdateRequestDto {

    private LocalDate orderDate;
    @Min(value = 1,message = "Quantity should be more than 0!!")
    private Integer quantity;

}
