// vn/iostar/demo/entity/User.java
package vn.iostar.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity @Table(name="users")
@Data @NoArgsConstructor @AllArgsConstructor
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    @NotBlank(message = "Username không được trống")
    private String username;

    @Column(nullable = false, length = 100)
    private String password; // BCrypt

    @Column(nullable = false, length = 30)
    private String role;     // ROLE_USER | ROLE_ADMIN
}
