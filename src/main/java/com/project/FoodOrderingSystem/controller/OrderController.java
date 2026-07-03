package com.project.FoodOrderingSystem.controller;

import com.project.FoodOrderingSystem.Service.OrderService;
import com.project.FoodOrderingSystem.dto.OrderAddRequestDto;
import com.project.FoodOrderingSystem.dto.OrderUpdateRequestDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {
    
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/order/{cid}/{mid}")
    public ResponseEntity<?> order(@PathVariable Integer cid,@PathVariable Integer mid,@RequestBody @Valid OrderAddRequestDto orderAddRequestDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return handleValidations(bindingResult);
        }
        return orderService.order(cid,mid,orderAddRequestDto);
    }

    @GetMapping("/getbyid/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable Integer id){
        return orderService.getOrdersById(id);
    }

    @GetMapping("/getall")
    public ResponseEntity<?> getAllOrder(){
        return orderService.getAllOrders();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateRestaurant(@PathVariable Integer id, @RequestBody OrderUpdateRequestDto orderUpdateRequestDto,BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return handleValidations(bindingResult);
        }
        return orderService.updateOrder(id,orderUpdateRequestDto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable Integer id){
        return orderService.deleteOrder(id);
    }
    
    public ResponseEntity<?> handleValidations(BindingResult bindingResult){
        Map<String,String> errors = new HashMap<>();
        for(FieldError error : bindingResult.getFieldErrors()){
            errors.put(error.getField(),error.getDefaultMessage());
        }
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
     }
}
