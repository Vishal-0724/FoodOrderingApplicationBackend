package com.project.FoodOrderingSystem.repository;

import com.project.FoodOrderingSystem.model.RestaurantModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<RestaurantModel,Integer> {


}
