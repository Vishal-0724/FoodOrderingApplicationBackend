package com.project.FoodOrderingSystem.controller;

import com.project.FoodOrderingSystem.Service.MenuItemService;
import com.project.FoodOrderingSystem.dto.MenuItemAddRequestDto;
import com.project.FoodOrderingSystem.dto.MenuItemUpdateRequestDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/menu")
public class MenuItemController {

    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @PostMapping("/add/{id}")
    public ResponseEntity<?> addMenuItem(@PathVariable Integer id,@RequestBody @Valid MenuItemAddRequestDto menuItemAddRequestDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return HandleValidations(bindingResult);
        }
        return menuItemService.addMenuItem(id,menuItemAddRequestDto);
    }

    @GetMapping("/getmenuitem/{id}")
    public ResponseEntity<?> getMenuItem(@PathVariable Integer id){
        return menuItemService.getMenuItem(id);
    }

    @GetMapping("/getmenu")
    public ResponseEntity<?> getMenu(){
        return menuItemService.getMenu();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMenuItem(@PathVariable Integer id, @RequestBody MenuItemUpdateRequestDto menuItemUpdateRequestDto){
        return menuItemService.updateMenuItem(id,menuItemUpdateRequestDto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMenuItem(@PathVariable Integer id){
        return menuItemService.deleteMenuItem(id);
    }

    public ResponseEntity<?> HandleValidations(BindingResult bindingResult){

        Map<String,String> errors = new HashMap<>();
        for(FieldError error : bindingResult.getFieldErrors()){
            errors.put(error.getField(),error.getDefaultMessage());
        }
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
    
}
