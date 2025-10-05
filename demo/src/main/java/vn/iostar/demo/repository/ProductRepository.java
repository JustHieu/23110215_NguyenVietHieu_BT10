package vn.iostar.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.iostar.demo.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
