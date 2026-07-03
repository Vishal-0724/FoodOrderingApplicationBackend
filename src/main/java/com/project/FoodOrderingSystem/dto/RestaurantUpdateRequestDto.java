package com.project.FoodOrderingSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class RestaurantUpdateRequestDto {

    private String name;
    private String location;
    private Double rating;

}
