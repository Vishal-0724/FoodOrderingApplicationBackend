package com.project.FoodOrderingSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class MenuItemAddRequestDto {

    @NotBlank(message = "Name cannot be blank!!")
    private String name;
    @NotNull(message = "Price cannot be null!!")
    private Double price;
    @NotBlank(message = "Category cannot be blank!!")
    private String category;
    @NotBlank(message = "Availability cannot be blank!!")
    private Boolean available;
    @NotBlank(message = "Restaurant cannot be blank!!")
    private String restaurant;

}
