package com.project.FoodOrderingSystem.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
@Table(name = "MenuItem")
public class MenuItemModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private Double price;
    private String category;
    private Boolean available;
    private String Restaurant;

    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    @JsonBackReference
    private RestaurantModel restaurantModel;

    @OneToMany(mappedBy = "menuItemModel",cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private List<OrderModel> orderModelList = new ArrayList<>();

}
