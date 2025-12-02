package com.example.demo.Repository;


import org.springframework.data.repository.CrudRepository;
import com.example.demo.Models.newProductModel;

public interface ProductRepository extends CrudRepository<newProductModel,Integer> {

}
