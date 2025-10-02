package mythduy.BaiTap9.config;

import mythduy.BaiTap9.entity.Category;
import mythduy.BaiTap9.entity.Product;
import mythduy.BaiTap9.entity.User;
import mythduy.BaiTap9.repository.CategoryRepository;
import mythduy.BaiTap9.repository.ProductRepository;
import mythduy.BaiTap9.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create sample users with roles
        
        // Admin user
        User admin = new User();
        admin.setFullname("Admin User");
        admin.setEmail("admin@demo.com");
        admin.setPassword("admin123");
        admin.setPhone("0123456789");
        admin.setRole(User.Role.ADMIN);
        admin = userRepository.save(admin);

        // Regular users
        User user1 = new User();
        user1.setFullname("Nguyen Van A");
        user1.setEmail("user@demo.com");
        user1.setPassword("user123");
        user1.setPhone("0987654321");
        user1.setRole(User.Role.USER);
        user1 = userRepository.save(user1);

        User user2 = new User();
        user2.setFullname("Tran Thi B");
        user2.setEmail("tranthib@example.com");
        user2.setPassword("password456");
        user2.setPhone("0555666777");
        user2.setRole(User.Role.USER);
        user2 = userRepository.save(user2);

        // Create sample categories
        Category category1 = new Category();
        category1.setName("Electronics");
        category1.setImages("https://example.com/electronics.jpg");
        category1 = categoryRepository.save(category1);

        Category category2 = new Category();
        category2.setName("Books");
        category2.setImages("https://example.com/books.jpg");
        category2 = categoryRepository.save(category2);

        Category category3 = new Category();
        category3.setName("Clothing");
        category3.setImages("https://example.com/clothing.jpg");
        category3 = categoryRepository.save(category3);

        // Create many-to-many relationships between users and categories
        Set<Category> adminCategories = new HashSet<>();
        adminCategories.add(category1);
        adminCategories.add(category2);
        adminCategories.add(category3);
        admin.setCategories(adminCategories);

        Set<Category> user1Categories = new HashSet<>();
        user1Categories.add(category1);
        user1Categories.add(category2);
        user1.setCategories(user1Categories);

        Set<Category> user2Categories = new HashSet<>();
        user2Categories.add(category2);
        user2Categories.add(category3);
        user2.setCategories(user2Categories);

        // Save users with categories
        userRepository.save(admin);
        userRepository.save(user1);
        userRepository.save(user2);

        // Create sample products
        Product product1 = new Product();
        product1.setTitle("Smartphone Samsung Galaxy");
        product1.setQuantity(10);
        product1.setDesc("Latest Samsung smartphone with great features");
        product1.setPrice(new BigDecimal("699.99"));
        product1.setUser(user1);
        product1.setCategory(category1);
        productRepository.save(product1);

        Product product2 = new Product();
        product2.setTitle("Laptop Dell XPS");
        product2.setQuantity(5);
        product2.setDesc("High-performance laptop for professionals");
        product2.setPrice(new BigDecimal("1299.99"));
        product2.setUser(user1);
        product2.setCategory(category1);
        productRepository.save(product2);

        Product product3 = new Product();
        product3.setTitle("Java Programming Book");
        product3.setQuantity(20);
        product3.setDesc("Comprehensive guide to Java programming");
        product3.setPrice(new BigDecimal("49.99"));
        product3.setUser(user2);
        product3.setCategory(category2);
        productRepository.save(product3);

        Product product4 = new Product();
        product4.setTitle("Spring Boot Book");
        product4.setQuantity(15);
        product4.setDesc("Learn Spring Boot framework from scratch");
        product4.setPrice(new BigDecimal("59.99"));
        product4.setUser(user2);
        product4.setCategory(category2);
        productRepository.save(product4);

        Product product5 = new Product();
        product5.setTitle("T-Shirt Cotton");
        product5.setQuantity(50);
        product5.setDesc("Comfortable cotton t-shirt");
        product5.setPrice(new BigDecimal("19.99"));
        product5.setUser(user2);
        product5.setCategory(category3);
        productRepository.save(product5);

        Product product6 = new Product();
        product6.setTitle("Jeans Denim");
        product6.setQuantity(30);
        product6.setDesc("Classic denim jeans");
        product6.setPrice(new BigDecimal("79.99"));
        product6.setUser(user2);
        product6.setCategory(category3);
        productRepository.save(product6);

        Product product7 = new Product();
        product7.setTitle("Wireless Headphones");
        product7.setQuantity(25);
        product7.setDesc("High-quality wireless headphones");
        product7.setPrice(new BigDecimal("129.99"));
        product7.setUser(admin);
        product7.setCategory(category1);
        productRepository.save(product7);

        System.out.println("Sample data initialized successfully!");
    }
}