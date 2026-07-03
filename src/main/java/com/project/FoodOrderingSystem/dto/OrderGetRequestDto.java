package com.project.FoodOrderingSystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
public class OrderGetRequestDto {

    @JsonProperty("order_id")
    private Integer id;
    @JsonProperty("order_date")
    private LocalDate orderDate;
    @JsonProperty("order_quantity")
    private Integer quantity;
    @JsonProperty("order_price")
    private Double totalPrice;
    @JsonProperty("order_customer_name")
    private String customer;
    @JsonProperty("order_MenuItem")
    private String MenuItem;
}
