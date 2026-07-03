package com.project.FoodOrderingSystem.Service;

import com.project.FoodOrderingSystem.dto.RestaurantAddRequestDto;
import com.project.FoodOrderingSystem.dto.RestaurantGetRequestDto;
import com.project.FoodOrderingSystem.dto.RestaurantUpdateRequestDto;
import com.project.FoodOrderingSystem.model.RestaurantModel;
import com.project.FoodOrderingSystem.repository.RestaurantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public ResponseEntity<String> addRestaurant(RestaurantAddRequestDto restaurantAddRequestDto){

        RestaurantModel restaurant = new RestaurantModel();
        restaurant.setName(restaurantAddRequestDto.getName());
        restaurant.setLocation(restaurantAddRequestDto.getLocation());
        restaurant.setRating(restaurantAddRequestDto.getRating());

        RestaurantModel model = restaurantRepository.save(restaurant);

        return new ResponseEntity<>("Restaurant with Id " + model.getId() + " successfully created!",HttpStatus.CREATED);

    }

    public ResponseEntity<?> getRestaurantById(Integer id){

        Optional<RestaurantModel> restaurantModelOptional = restaurantRepository.findById(id);

        if(restaurantModelOptional.isPresent()) {
            RestaurantModel restaurantModel = restaurantModelOptional.get();
            RestaurantGetRequestDto restaurantGetRequestDto = new RestaurantGetRequestDto(restaurantModel.getId(), restaurantModel.getName(), restaurantModel.getLocation(), restaurantModel.getRating());

            return new ResponseEntity<>(restaurantGetRequestDto,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Restaurant with id not found!!",HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<?> getAllRestaurant() {

        List<RestaurantModel> restaurantModelList = restaurantRepository.findAll();
        List<RestaurantGetRequestDto> restaurantGetRequestDto= new ArrayList<>();

        if (restaurantModelList.isEmpty()) {
            return new ResponseEntity<>("Restaurants not added yet!!", HttpStatus.BAD_REQUEST);
        }

        for (RestaurantModel m : restaurantModelList) {
            restaurantGetRequestDto.add(new RestaurantGetRequestDto(m.getId(), m.getName(), m.getLocation() , m.getRating()));
        }

        return new ResponseEntity<>(restaurantGetRequestDto, HttpStatus.OK);

    }

    public ResponseEntity<?> updateRestaurant(Integer id, RestaurantUpdateRequestDto restaurantUpdateRequestDto){

        Optional<RestaurantModel> restaurantModelOptional = restaurantRepository.findById(id);

        if(restaurantModelOptional.isPresent()) {

            RestaurantModel restaurantModel = restaurantModelOptional.get();

            if(restaurantUpdateRequestDto.getName() != null) {
                restaurantModel.setName(restaurantUpdateRequestDto.getName());
            }
            if(restaurantUpdateRequestDto.getLocation() != null){
                restaurantModel.setLocation(restaurantUpdateRequestDto.getLocation());
            }
            if(restaurantUpdateRequestDto.getRating() != null){
                restaurantModel.setRating(restaurantUpdateRequestDto.getRating());
            }
            restaurantRepository.save(restaurantModel);
            return new ResponseEntity<>("Restaurant details updated successfully!",HttpStatus.OK);

        }
        else{
            return new ResponseEntity<>("Restaurant with id not found!!",HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<String> deleteRestaurant(Integer id){

        Optional<RestaurantModel> restaurantModelOptional = restaurantRepository.findById(id);

        if(restaurantModelOptional.isPresent()) {
            RestaurantModel restaurantModel = restaurantModelOptional.get();
            restaurantRepository.delete(restaurantModel);
            return new ResponseEntity<>("Restaurant deleted successfully!",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Restaurant with id not found!!",HttpStatus.NOT_FOUND);
        }
    }

}
