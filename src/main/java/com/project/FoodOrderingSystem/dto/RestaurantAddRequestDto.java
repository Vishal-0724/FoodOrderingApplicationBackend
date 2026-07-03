package com.project.FoodOrderingSystem.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class RestaurantAddRequestDto {

    @NotBlank(message = "Name cannot be blank!!")
    private String name;
    @NotBlank(message = "location cannot be blank!!")
    private String location;
    @NotNull(message = "Rating cannot be null!!")
    @Min(value = 0,message = "Rating Should be more than 0!!")
    @Max(value = 5,message = "Rating Should be less than 5!!")
    private Double rating;

}
