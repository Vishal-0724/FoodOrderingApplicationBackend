package com.project.FoodOrderingSystem.Service;

import com.project.FoodOrderingSystem.dto.CustomerAddRequestDto;
import com.project.FoodOrderingSystem.dto.CustomerGetRequestDto;
import com.project.FoodOrderingSystem.dto.CustomerUpdateRequestDto;
import com.project.FoodOrderingSystem.model.CustomerModel;
import com.project.FoodOrderingSystem.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public ResponseEntity<String> addCustomer(CustomerAddRequestDto customerAddRequestDto){

        if(customerRepository.existsByEmail(customerAddRequestDto.getEmail())){
            return new ResponseEntity<>("Customer with Email Id already exists!!",HttpStatus.CONFLICT);
        }

        CustomerModel customer = new CustomerModel();
        customer.setName(customerAddRequestDto.getName());
        customer.setEmail(customerAddRequestDto.getEmail());
        customer.setPhone(customerAddRequestDto.getPhone());
        customer.setAddress(customerAddRequestDto.getAddress());

        CustomerModel model = customerRepository.save(customer);

        return new ResponseEntity<>("Customer with Id " + model.getId() + " successfully created!",HttpStatus.CREATED);

    }

    public ResponseEntity<?> getCustomerByEmail(String email){

          if(customerRepository.existsByEmail(email)){
              Optional<CustomerModel> customerModelOptional = customerRepository.findByEmail(email);

              CustomerModel customerModel = customerModelOptional.get();
              CustomerGetRequestDto customerGetRequestDto = new CustomerGetRequestDto(customerModel.getId(), customerModel.getName(), customerModel.getEmail(), customerModel.getPhone(),
                      customerModel.getAddress());

              return new ResponseEntity<>(customerGetRequestDto,HttpStatus.OK);

          }
          else{
              return new ResponseEntity<>("Customer with email not found!!",HttpStatus.NOT_FOUND);
          }
    }

    public ResponseEntity<?> getAllCustomer() {

        List<CustomerModel> customerModelList = customerRepository.findAll();
        List<CustomerGetRequestDto> customerGetRequestDto= new ArrayList<>();

        if (customerModelList.isEmpty()) {
            return new ResponseEntity<>("Customers not added yet!!", HttpStatus.BAD_REQUEST);
        }

        for (CustomerModel m : customerModelList) {
            customerGetRequestDto.add(new CustomerGetRequestDto(m.getId(), m.getName(), m.getEmail(), m.getPhone(), m.getAddress()));
        }

        return new ResponseEntity<>(customerGetRequestDto, HttpStatus.OK);

    }

    public ResponseEntity<?> updateCustomer(String email, CustomerUpdateRequestDto customerUpdateRequestDto){

        if(customerRepository.existsByEmail(email)){
            Optional<CustomerModel> customerModelOptional = customerRepository.findByEmail(email);

            CustomerModel customerModel = customerModelOptional.get();

            if(customerUpdateRequestDto.getName() != null) {
                customerModel.setName(customerUpdateRequestDto.getName());
            }
            if(customerUpdateRequestDto.getEmail() != null){
                customerModel.setEmail(customerUpdateRequestDto.getEmail());
            }
            if(customerUpdateRequestDto.getPhone() != null){
                customerModel.setPhone(customerUpdateRequestDto.getPhone());
            }
            if(customerUpdateRequestDto.getAddress() != null){
                customerModel.setAddress(customerUpdateRequestDto.getAddress());
            }
            customerRepository.save(customerModel);
            return new ResponseEntity<>("Customer details updated successfully!",HttpStatus.OK);

        }
        else{
            return new ResponseEntity<>("Customer with email not found!!",HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<String> deleteCustomer(String email){

        if(customerRepository.existsByEmail(email)){
            Optional<CustomerModel> customerModelOptional = customerRepository.findByEmail(email);

            CustomerModel customerModel = customerModelOptional.get();
            customerRepository.delete(customerModel);

            return new ResponseEntity<>("Customer deleted successfully!",HttpStatus.OK);

        }
        else{
            return new ResponseEntity<>("Customer with email not found!!",HttpStatus.NOT_FOUND);
        }
    }

}
