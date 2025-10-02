package mythduy.BaiTap9.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import mythduy.BaiTap9.entity.User;
import mythduy.BaiTap9.service.AuthService;
import mythduy.BaiTap9.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, 
                       @RequestParam String password, 
                       HttpSession session, 
                       RedirectAttributes redirectAttributes) {
        User user = authService.authenticate(email, password);
        
        if (user != null) {
            session.setAttribute("currentUser", user);
            
            if (authService.isAdmin(user)) {
                return "redirect:/admin/dashboard";
            } else {
                return "redirect:/user/dashboard";
            }
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Email hoặc mật khẩu không đúng!");
            return "redirect:/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute User user, 
                          BindingResult bindingResult, 
                          Model model, 
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            // Set default role as USER
            user.setRole(User.Role.USER);
            userService.createUser(user);
            redirectAttributes.addFlashAttribute("successMessage", "Đăng ký thành công! Hãy đăng nhập.");
            return "redirect:/login";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Email đã tồn tại!");
            return "register";
        }
    }

    @GetMapping("/user/dashboard")
    public String userDashboard(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || !authService.isUser(currentUser)) {
            return "redirect:/login";
        }
        model.addAttribute("user", currentUser);
        return "user-dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null || !authService.isAdmin(currentUser)) {
            return "redirect:/login";
        }
        model.addAttribute("user", currentUser);
        return "admin-dashboard";
    }
}