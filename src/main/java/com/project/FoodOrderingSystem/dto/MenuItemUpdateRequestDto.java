package com.project.FoodOrderingSystem.dto;

import lombok.Getter;

@Getter
public class MenuItemUpdateRequestDto {

    private String name;
    private Double price;
    private String category;
    private Boolean available;
    private String Restaurant;

}
