package mythduy.BaiTap9.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/products")
    public String products() {
        return "products";
    }

    @GetMapping("/users")
    public String users() {
        return "users";
    }

    @GetMapping("/categories")
    public String categories() {
        return "categories";
    }
    
    @GetMapping("/demo")
    public String demo() {
        return "demo";
    }
}