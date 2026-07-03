package com.project.FoodOrderingSystem.Service;

import com.project.FoodOrderingSystem.dto.MenuItemAddRequestDto;
import com.project.FoodOrderingSystem.dto.MenuItemGetRequestDto;
import com.project.FoodOrderingSystem.dto.MenuItemUpdateRequestDto;
import com.project.FoodOrderingSystem.model.MenuItemModel;
import com.project.FoodOrderingSystem.model.RestaurantModel;
import com.project.FoodOrderingSystem.repository.MenuItemsRepository;
import com.project.FoodOrderingSystem.repository.RestaurantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MenuItemService {
    
    private final MenuItemsRepository menuItemsRepository;
    private final RestaurantRepository restaurantRepository;

    public MenuItemService(MenuItemsRepository menuItemsRepository, RestaurantRepository restaurantRepository) {
        this.menuItemsRepository = menuItemsRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public ResponseEntity<String> addMenuItem(Integer id,MenuItemAddRequestDto menuItemAddRequestDto){

        if(menuItemsRepository.existsByName(menuItemAddRequestDto.getName())){
            return new ResponseEntity<>("Menu item already exists by this name",HttpStatus.CONFLICT);
        }

        Optional<RestaurantModel> restaurantModelOptional = restaurantRepository.findById(id);
        if(restaurantModelOptional.isPresent()){
            RestaurantModel restaurantModel = restaurantModelOptional.get();

            MenuItemModel menuItem = new MenuItemModel();
            menuItem.setName(menuItemAddRequestDto.getName());
            menuItem.setPrice(menuItemAddRequestDto.getPrice());
            menuItem.setCategory(menuItemAddRequestDto.getCategory());
            menuItem.setAvailable(menuItemAddRequestDto.getAvailable());
            menuItem.setRestaurant(restaurantModel.getName());
            menuItem.setRestaurantModel(restaurantModel);

            MenuItemModel model = menuItemsRepository.save(menuItem);

            return new ResponseEntity<>("MenuItem with Id " + model.getId() + " successfully created!", HttpStatus.CREATED);
        }
        else{
            return new ResponseEntity<>("No restaurant exists by this id",HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<?> getMenuItem(Integer id){

        Optional<MenuItemModel> menuItemModelOptional = menuItemsRepository.findById(id);

        if(menuItemModelOptional.isPresent()) {
            MenuItemModel menuItemModel = menuItemModelOptional.get();
            MenuItemGetRequestDto menuItemGetRequestDto = new MenuItemGetRequestDto(menuItemModel.getId(), menuItemModel.getName(), menuItemModel.getPrice() ,menuItemModel.getCategory(),menuItemModel.getAvailable() ,menuItemModel.getRestaurant());

            return new ResponseEntity<>(menuItemGetRequestDto,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("MenuItem with id not found!!",HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<?> getMenu() {

        List<MenuItemModel> menuItemModelList = menuItemsRepository.findAll();
        List<MenuItemGetRequestDto> menuItemGetRequestDto= new ArrayList<>();

        if (menuItemModelList.isEmpty()) {
            return new ResponseEntity<>("MenuItems not added yet!!", HttpStatus.BAD_REQUEST);
        }

        for (MenuItemModel m : menuItemModelList) {
            menuItemGetRequestDto.add(new MenuItemGetRequestDto(m.getId(), m.getName(), m.getPrice() ,m.getCategory(),m.getAvailable() ,m.getRestaurant()));
        }

        return new ResponseEntity<>(menuItemGetRequestDto, HttpStatus.OK);

    }

    public ResponseEntity<?> updateMenuItem(Integer id, MenuItemUpdateRequestDto menuItemUpdateRequestDto){

        Optional<MenuItemModel> menuItemModelOptional = menuItemsRepository.findById(id);

        if(menuItemModelOptional.isPresent()) {

            MenuItemModel menuItemModel = menuItemModelOptional.get();

            if(menuItemUpdateRequestDto.getName() != null) {
                menuItemModel.setName(menuItemUpdateRequestDto.getName());
            }
            if(menuItemUpdateRequestDto.getPrice() != null){
                menuItemModel.setPrice(menuItemUpdateRequestDto.getPrice());
            }
            if(menuItemUpdateRequestDto.getCategory() != null){
                menuItemModel.setCategory(menuItemUpdateRequestDto.getCategory());
            }
            if(menuItemUpdateRequestDto.getAvailable() != null){
                menuItemModel.setAvailable(menuItemUpdateRequestDto.getAvailable());
            }

            menuItemsRepository.save(menuItemModel);
            return new ResponseEntity<>("MenuItem details updated successfully!",HttpStatus.OK);

        }
        else{
            return new ResponseEntity<>("MenuItem with id not found!!",HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<String> deleteMenuItem(Integer id){

        Optional<MenuItemModel> menuItemModelOptional = menuItemsRepository.findById(id);

        if(menuItemModelOptional.isPresent()) {
            MenuItemModel MenuItemModel = menuItemModelOptional.get();
            menuItemsRepository.delete(MenuItemModel);
            return new ResponseEntity<>("MenuItem deleted successfully!",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("MenuItem with id not found!!",HttpStatus.NOT_FOUND);
        }
    }
    
}


