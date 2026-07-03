package com.project.FoodOrderingSystem.Service;

import com.project.FoodOrderingSystem.dto.OrderGetRequestDto;
import com.project.FoodOrderingSystem.dto.OrderAddRequestDto;
import com.project.FoodOrderingSystem.dto.OrderUpdateRequestDto;
import com.project.FoodOrderingSystem.model.CustomerModel;
import com.project.FoodOrderingSystem.model.MenuItemModel;
import com.project.FoodOrderingSystem.model.OrderModel;
import com.project.FoodOrderingSystem.repository.CustomerRepository;
import com.project.FoodOrderingSystem.repository.MenuItemsRepository;
import com.project.FoodOrderingSystem.repository.OrderRepository;
import com.project.FoodOrderingSystem.repository.RestaurantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final RestaurantRepository restaurantRepository;
    private final MenuItemsRepository menuItemsRepository;

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository, RestaurantRepository restaurantRepository, MenuItemsRepository menuItemsRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.restaurantRepository = restaurantRepository;
        this.menuItemsRepository = menuItemsRepository;
    }

    public ResponseEntity<String> order(Integer cid, Integer mid, OrderAddRequestDto orderAddRequestDto){

        Optional<CustomerModel> customerModelOptional =  customerRepository.findById(cid);
//        Optional<RestaurantModel> restaurantModelOptional = restaurantRepository.findById(rid);
        Optional<MenuItemModel> menuItemModelOptional = menuItemsRepository.findById(mid);

        if(customerModelOptional .isPresent()){
           if(menuItemModelOptional.isPresent()){

               MenuItemModel menuItemModel = menuItemModelOptional.get();
               if(menuItemModel.getAvailable() == false){
                   return new ResponseEntity<>("MenuItem not available",HttpStatus.BAD_REQUEST);
               }

               CustomerModel customerModel = customerModelOptional.get();
               OrderModel orderModel = new OrderModel();

               orderModel.setOrderDate(orderAddRequestDto.getOrderDate());
               orderModel.setQuantity(orderAddRequestDto.getQuantity());
               orderModel.setTotalPrice(menuItemModel.getPrice() * orderAddRequestDto.getQuantity());
               orderModel.setCustomer(customerModel.getName());
               orderModel.setMenuItem(menuItemModel.getName());
               orderModel.setCustomerModel(customerModel);
               orderModel.setMenuItemModel(menuItemModel);

               OrderModel model = orderRepository.save(orderModel);

               return new ResponseEntity<>("Order with Id " + model.getId() + " on " + model.getOrderDate() + " is successful",HttpStatus.OK);

           }
           else{
               return new ResponseEntity<>("No item found by this Id", HttpStatus.NOT_FOUND);
           }
        }
        else{
            return new ResponseEntity<>("Create an customer account first and try again!!", HttpStatus.BAD_REQUEST);
        }

    }

    public ResponseEntity<?> getAllOrders(){

        List<OrderModel> orderModelList = orderRepository.findAll();
        List<OrderGetRequestDto> orderGetRequestDtoList = new ArrayList<>();

        if(orderModelList.isEmpty()){
            return new ResponseEntity<>("No orders yet",HttpStatus.NOT_FOUND);
        }

        for(OrderModel m : orderModelList){
            orderGetRequestDtoList.add(new OrderGetRequestDto(m.getId(),m.getOrderDate(),m.getQuantity(),m.getTotalPrice(),m.getCustomer(),m.getMenuItem()));
        }

        return new ResponseEntity<>(orderGetRequestDtoList,HttpStatus.OK);

    }

    public ResponseEntity<?> getOrdersById(Integer id){

        Optional<OrderModel> orderModelOptional = orderRepository.findById(id);
        if(orderModelOptional.isPresent()){

            OrderModel orderModel = orderModelOptional.get();
            OrderGetRequestDto orderGetRequestDto = new OrderGetRequestDto(orderModel.getId(), orderModel.getOrderDate() ,orderModel.getQuantity(),orderModel.getTotalPrice(),orderModel.getCustomer(),orderModel.getMenuItem());
            return new ResponseEntity<>(orderGetRequestDto,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("No orders found by this Id!!",HttpStatus.NOT_FOUND);
        }

    }

    public ResponseEntity<String> updateOrder(Integer id, OrderUpdateRequestDto orderupdateRequestDto) {

        Optional<OrderModel> orderModelOptional = orderRepository.findById(id);

        if (orderModelOptional.isPresent()) {

            OrderModel orderModel = orderModelOptional.get();
            if(orderupdateRequestDto.getOrderDate() != null){
                orderModel.setOrderDate(orderupdateRequestDto.getOrderDate());
            }
            if(orderupdateRequestDto.getQuantity() != null){
                orderModel.setQuantity(orderupdateRequestDto.getQuantity());
                orderModel.setTotalPrice(orderupdateRequestDto.getQuantity()*orderModel.getMenuItemModel().getPrice());
            }

            orderRepository.save(orderModel);

            return new ResponseEntity<>("Order successfully updated!!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("No orders found by this Id!!", HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<String> deleteOrder(Integer id){

        Optional<OrderModel> orderModelOptional = orderRepository.findById(id);
        if (orderModelOptional.isPresent()) {
            OrderModel orderModel = orderModelOptional.get();
            orderRepository.delete(orderModel);
            return new ResponseEntity<>("Order deleted successfully!",HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Order with id not found!!",HttpStatus.NOT_FOUND);
        }
    }

}
