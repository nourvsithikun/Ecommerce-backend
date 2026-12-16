package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
