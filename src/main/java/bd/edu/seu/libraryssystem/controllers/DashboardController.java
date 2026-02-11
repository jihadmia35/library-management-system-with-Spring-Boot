package bd.edu.seu.libraryssystem.controllers;

import bd.edu.seu.libraryssystem.dto.DashboardDto;
import bd.edu.seu.libraryssystem.services.DashboardService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    // Constructor Injection
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping({"/","dashboard"})
    public String dashboard(java.security.Principal principal, Model model) {
        // 1. Get User Name from Spring Security
        String email = principal.getName();

        // You might want to fetch the full name from the DB using the email if needed
        // For now, let's just show the email or fetch the user
        // User user = userService.get(email);
        // model.addAttribute("name", user.getFullName());

        model.addAttribute("name", email); // or fetch full name via service

        // 3. Fetch Database Stats
        DashboardDto stats = dashboardService.getDashboardStats();
        model.addAttribute("stats", stats);

        return "dashboard";
    }

    // Logout is handled by Spring Security now, so this method can be removed or
    // kept as a fallback redirects
    // But since we configured /logout in SecurityConfig, we don't strictly need
    // this.
    // However, if we keep it, it should just redirect or be removed to avoid
    // conflicts.
    // Best to remove it as SecurityConfig handles /logout POST.

    @GetMapping("student_profile")
    public String studentProfile() {
        return "student_profile";
    }
}