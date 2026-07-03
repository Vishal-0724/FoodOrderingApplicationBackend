package com.project.FoodOrderingSystem.repository;

import com.project.FoodOrderingSystem.model.MenuItemModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuItemsRepository extends JpaRepository<MenuItemModel,Integer> {
    boolean existsByName(String name);
}
