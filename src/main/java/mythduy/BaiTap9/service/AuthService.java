package mythduy.BaiTap9.service;

import mythduy.BaiTap9.entity.User;
import mythduy.BaiTap9.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User authenticate(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // Trong thực tế, bạn nên hash password
            if (user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    public boolean isAdmin(User user) {
        return user != null && user.getRole() == User.Role.ADMIN;
    }

    public boolean isUser(User user) {
        return user != null && user.getRole() == User.Role.USER;
    }
}