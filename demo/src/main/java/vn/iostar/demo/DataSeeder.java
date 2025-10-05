// vn/iostar/demo/DataSeeder.java
package vn.iostar.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import vn.iostar.demo.entity.Category;
import vn.iostar.demo.entity.User;
import vn.iostar.demo.repository.CategoryRepository;
import vn.iostar.demo.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            var admin = new User(null,"admin", encoder.encode("123456"), "ROLE_ADMIN");
            var user  = new User(null,"user",  encoder.encode("123456"), "ROLE_USER");
            userRepository.save(admin);
            userRepository.save(user);
        }
        if (categoryRepository.count() == 0) {
            categoryRepository.save(new Category(null,"Điện thoại"));
            categoryRepository.save(new Category(null,"Laptop"));
            categoryRepository.save(new Category(null,"Phụ kiện"));
        }
    }
}
