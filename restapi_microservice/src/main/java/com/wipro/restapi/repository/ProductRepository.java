package com.wipro.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.restapi.entity.Product;

@Repository
public interface ProductRepository  extends JpaRepository<Product, Integer> {

}