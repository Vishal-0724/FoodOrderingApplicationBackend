package com.project.FoodOrderingSystem.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Restaurant")
public class RestaurantModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String location;
    private Double rating;

    @OneToMany(mappedBy = "restaurantModel",cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private List<MenuItemModel> menuItemModelList = new ArrayList<>();



//    Restaurant
//     |
//    OneToMany
//     |
//    MenuItem

}
