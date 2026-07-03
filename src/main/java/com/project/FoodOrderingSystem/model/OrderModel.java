package com.project.FoodOrderingSystem.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "orders")
public class OrderModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate orderDate;
    private Integer quantity;
    private Double totalPrice;
    private String customer;
    private String MenuItem;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    @JsonBackReference
    private CustomerModel customerModel;

    @ManyToOne
    @JoinColumn(name = "menu_id")
    @JsonBackReference
    private MenuItemModel menuItemModel;


    //    Order
//     |
//    ManyToOne

//            MenuItem

}
