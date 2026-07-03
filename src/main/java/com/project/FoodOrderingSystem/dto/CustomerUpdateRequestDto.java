package com.project.FoodOrderingSystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerUpdateRequestDto {

    private String name;
    @Email(message = "Not a valid email id!!")
    private String email;
    @Pattern( regexp = "^[0-9]{10}$")
    private String phone;
    private String address;

}
