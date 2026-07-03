package com.project.FoodOrderingSystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class MenuItemGetRequestDto {

    @JsonProperty("MenuItem_id")
    private Integer id;
    @JsonProperty("MenuItem_name")
    private String name;
    @JsonProperty("MenuItem_price")
    private Double price;
    @JsonProperty("MenuItem_category")
    private String category;
    @JsonProperty("MenuItem_availability")
    private Boolean available;
    @JsonProperty("MenuItem_Restaurant")
    private String Restaurant;
    
}
