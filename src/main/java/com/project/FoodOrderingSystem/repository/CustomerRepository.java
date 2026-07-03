package com.project.FoodOrderingSystem.repository;

import com.project.FoodOrderingSystem.model.CustomerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerModel,Integer> {

    boolean existsByEmail(String email);
    Optional<CustomerModel> findByEmail(String email);
    //    List<AuthorModel> findByAuthorName(String authorName);
}
