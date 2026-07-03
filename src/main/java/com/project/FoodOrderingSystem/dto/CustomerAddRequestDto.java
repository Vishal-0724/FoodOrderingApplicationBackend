package com.project.FoodOrderingSystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
public class CustomerAddRequestDto {

    @NotBlank(message = "Name cannot be blank!!")
    private String name;
    @NotBlank(message = "Email cannot be blank!!")
    @Email(message = "Not a valid email id!!")
    private String email;
    @NotBlank(message = "Phone number cannot be blank!!")
    @Pattern(regexp = "^[0-9]{10}$")
    private String phone;
    @NotBlank(message = "Address cannot be blank!!")
    private String address;

}
