package com.ecommerce.AlaeEddine_MsProducts.Repository;


import com.ecommerce.AlaeEddine_MsProducts.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}