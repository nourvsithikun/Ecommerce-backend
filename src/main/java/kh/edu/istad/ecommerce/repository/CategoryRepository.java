package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
