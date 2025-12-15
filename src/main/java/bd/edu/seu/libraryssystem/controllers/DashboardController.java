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

    @GetMapping("/")
    public String dashboard(HttpSession session, Model model) {
        // 1. Check Login
        if(session.getAttribute("name") == null) {
            return "redirect:/login";
        }

        // 2. Add User Name
        String username = (String) session.getAttribute("name");
        model.addAttribute("name", username);

        // 3. Fetch Database Stats
        DashboardDto stats = dashboardService.getDashboardStats();
        model.addAttribute("stats", stats);

        return "dashboard";
    }

    @GetMapping("logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("student_profile")
    public String studentProfile(){
        return "student_profile";
    }
}