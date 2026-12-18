package com.campusfix.config;

import com.campusfix.controller.StudentController;
import com.campusfix.controller.StaffController;
import jakarta.servlet.http.*;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import java.util.UUID;

public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                             Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod method))
            return true;

        HttpSession session = request.getSession();
        String role = (String) session.getAttribute("role");
        Class<?> controller = method.getBeanType();

        if ((controller == StudentController.class && !"STUDENT".equals(role))
                || (controller == StaffController.class && !"STAFF".equals(role))) {
            response.sendRedirect(request.getContextPath() + "/");
            return false;
        }

        // A hidden form token prevents another website from submitting our forms.
        String token = (String) session.getAttribute("csrf");
        if (token == null) {
            token = UUID.randomUUID().toString();
            session.setAttribute("csrf", token);
        }
        if ("POST".equals(request.getMethod()) && !token.equals(request.getParameter("csrf"))) {
            response.sendError(403, "Invalid form token. Reload the page.");
            return false;
        }
        return true;
    }
}
