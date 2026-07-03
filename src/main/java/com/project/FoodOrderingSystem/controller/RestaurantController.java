package com.project.FoodOrderingSystem.controller;

import com.project.FoodOrderingSystem.Service.RestaurantService;
import com.project.FoodOrderingSystem.dto.RestaurantAddRequestDto;
import com.project.FoodOrderingSystem.dto.RestaurantUpdateRequestDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {
    
    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addRestaurant(@RequestBody @Valid RestaurantAddRequestDto restaurantAddRequestDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return HandleValidations(bindingResult);
        }
        return restaurantService.addRestaurant(restaurantAddRequestDto);
    }

    @GetMapping("/getbyid/{id}")
    public ResponseEntity<?> getRestaurantById(@PathVariable Integer id){
        return restaurantService.getRestaurantById(id);
    }

    @GetMapping("/getall")
    public ResponseEntity<?> getAllRestaurant(){
        return restaurantService.getAllRestaurant();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateRestaurant(@PathVariable Integer id, @RequestBody RestaurantUpdateRequestDto restaurantUpdateRequestDto){
        return restaurantService.updateRestaurant(id,restaurantUpdateRequestDto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteRestaurant(@PathVariable Integer id){
        return restaurantService.deleteRestaurant(id);
    }

    public ResponseEntity<?> HandleValidations(BindingResult bindingResult){

        Map<String,String> errors = new HashMap<>();
        for(FieldError error : bindingResult.getFieldErrors()){
            errors.put(error.getField(),error.getDefaultMessage());
        }
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

}
