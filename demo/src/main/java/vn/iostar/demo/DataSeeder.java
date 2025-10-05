package vn.iostar.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import vn.iostar.demo.entity.Category;
import vn.iostar.demo.entity.User;
import vn.iostar.demo.repository.CategoryRepository;
import vn.iostar.demo.repository.UserRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("123456");
            admin.setRole("ADMIN");
            userRepository.save(admin);

            User user = new User();
            user.setUsername("user");
            user.setPassword("123456");
            user.setRole("USER");
            userRepository.save(user);
        }

        if (categoryRepository.count() == 0) {
            Category cat1 = new Category();
            cat1.setName("Điện thoại");

            Category cat2 = new Category();
            cat2.setName("Laptop");

            Category cat3 = new Category();
            cat3.setName("Phụ kiện");

            categoryRepository.save(cat1);
            categoryRepository.save(cat2);
            categoryRepository.save(cat3);
        }
    }
}
