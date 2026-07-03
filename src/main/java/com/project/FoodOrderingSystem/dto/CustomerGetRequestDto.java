package com.project.FoodOrderingSystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class CustomerGetRequestDto {

    @JsonProperty("Customer_id")
    private Integer id;
    @JsonProperty("Customer_name")
    private String name;
    @JsonProperty("Customer_email")
    private String email;
    @JsonProperty("Customer_phoneNumber")
    private String phone;
    @JsonProperty("Customer_address")
    private String address;

}
