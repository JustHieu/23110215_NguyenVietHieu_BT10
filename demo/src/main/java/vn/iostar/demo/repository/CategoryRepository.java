// vn/iostar/demo/repository/CategoryRepository.java
package vn.iostar.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.iostar.demo.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {}
