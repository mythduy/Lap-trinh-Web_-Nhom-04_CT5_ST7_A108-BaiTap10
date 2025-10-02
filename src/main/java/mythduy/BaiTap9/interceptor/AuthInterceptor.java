package mythduy.BaiTap9.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import mythduy.BaiTap9.entity.User;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("currentUser");

        // Allow access to public pages
        if (uri.equals("/login") || uri.equals("/register") || 
            uri.startsWith("/css/") || uri.startsWith("/js/") || 
            uri.startsWith("/images/") || uri.startsWith("/graphql") ||
            uri.startsWith("/graphiql") || uri.equals("/")) {
            return true;
        }

        // Check if user is logged in
        if (currentUser == null) {
            response.sendRedirect("/login");
            return false;
        }

        // Check admin access
        if (uri.startsWith("/admin/")) {
            if (currentUser.getRole() != User.Role.ADMIN) {
                response.sendRedirect("/login");
                return false;
            }
        }

        // Check user access
        if (uri.startsWith("/user/")) {
            if (currentUser.getRole() != User.Role.USER) {
                response.sendRedirect("/login");
                return false;
            }
        }

        // For products, categories management - only admin
        if (uri.startsWith("/products") || uri.startsWith("/categories")) {
            if (currentUser.getRole() != User.Role.ADMIN) {
                response.sendRedirect("/login");
                return false;
            }
        }

        return true;
    }
}