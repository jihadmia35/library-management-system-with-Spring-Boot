package bd.edu.seu.libraryssystem.controllers;

import bd.edu.seu.libraryssystem.dto.LoginDto;
import bd.edu.seu.libraryssystem.dto.RegisterDto;
import bd.edu.seu.libraryssystem.models.User;
import bd.edu.seu.libraryssystem.services.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthenticationController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    AuthenticationController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("login")
    public String login(Model model) {
        model.addAttribute("dto", new LoginDto("", ""));
        return "login";
    }

    @GetMapping("register")
    public String register(Model model) {
        model.addAttribute("dto", new RegisterDto("", "", "", "", ""));
        return "register";
    }

    @PostMapping("register")
    public String doRegister(@ModelAttribute RegisterDto dto) {
        if (!dto.password().equals(dto.confirmPassword())) {
            return "redirect:/register?error=password_mismatch";
        }

        if (userService.get(dto.email()) != null) {
            return "redirect:/register?error=email_exists";
        }

        String hashedPassword = passwordEncoder.encode(dto.password());
        User user = new User(dto.name(), dto.email(), hashedPassword);
        userService.save(user);

        return "redirect:/login?success";
    }
}
