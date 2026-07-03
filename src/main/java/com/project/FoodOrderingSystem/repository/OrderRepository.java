package com.project.FoodOrderingSystem.repository;

import com.project.FoodOrderingSystem.model.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderModel,Integer> {


}
