package com.project.FoodOrderingSystem.controller;

import com.project.FoodOrderingSystem.Service.CustomerService;
import com.project.FoodOrderingSystem.dto.CustomerAddRequestDto;
import com.project.FoodOrderingSystem.dto.CustomerUpdateRequestDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCustomer(@RequestBody @Valid CustomerAddRequestDto customerAddRequestDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return HandleValidations(bindingResult);
        }
        return customerService.addCustomer(customerAddRequestDto);
    }

    @GetMapping("/getbyid/{email}")
    public ResponseEntity<?> getCustomerById(@PathVariable String email){
        return customerService.getCustomerByEmail(email);
    }

    @GetMapping("/getall")
    public ResponseEntity<?> getAllCustomer(){
        return customerService.getAllCustomer();
    }

    @PutMapping("/update/{email}")
    public ResponseEntity<?> updateCustomer(@PathVariable String email,@RequestBody @Valid CustomerUpdateRequestDto customerUpdateRequestDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return HandleValidations(bindingResult);
        }
        return customerService.updateCustomer(email,customerUpdateRequestDto);
    }

    @DeleteMapping("/delete/{email}")
    public ResponseEntity<String> deleteCustomer(@PathVariable String email){
        return customerService.deleteCustomer(email);
    }


    public ResponseEntity<?> HandleValidations(BindingResult bindingResult){

        Map<String,String> errors = new HashMap<>();
        for(FieldError error : bindingResult.getFieldErrors()){
            errors.put(error.getField(),error.getDefaultMessage());
        }
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

}
