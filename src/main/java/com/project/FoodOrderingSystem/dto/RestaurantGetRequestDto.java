package com.project.FoodOrderingSystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class RestaurantGetRequestDto {

    @JsonProperty("Restaurant_id")
    private Integer id;
    @JsonProperty("Restaurant_name")
    private String name;
    @JsonProperty("Restaurant_email")
    private String Location;
    @JsonProperty("Restaurant_phoneNumber")
    private Double rating;

    
}
