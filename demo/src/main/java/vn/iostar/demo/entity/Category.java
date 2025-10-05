// vn/iostar/demo/entity/Category.java
package vn.iostar.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity @Table(name="categories")
@Data @NoArgsConstructor @AllArgsConstructor
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Tên không được để trống")
    @Size(max=50, message="Tên tối đa 50 ký tự")
    @Column(nullable=false, length=50, unique=true)
    private String name;
}
