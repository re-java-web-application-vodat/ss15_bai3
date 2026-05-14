package com.ss15_01.repository;


import com.ss15_01.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer stockQuantity
    );
}

//
//Phần 1 - Phân tích logic
//
//Hàm hiện tại:
//
//List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);
//
//Có 2 sai sót so với yêu cầu nghiệp vụ:
//
//Sai sót 1: Dùng LessThan thay vì LessThanEqual
//Nghiệp vụ yêu cầu:
//
//Giá sản phẩm phải nhỏ hơn hoặc bằng mức giá khách nhập.
//
//Nhưng:
//
//PriceLessThan
//
//chỉ tương ứng với:
//
//price < maxPrice
//
//=> Không lấy các sản phẩm có giá đúng bằng maxPrice.