package bd.edu.seu.libraryssystem.controllers;

import bd.edu.seu.libraryssystem.dto.LoginDto;
import bd.edu.seu.libraryssystem.dto.RegisterDto;
import bd.edu.seu.libraryssystem.models.User;
import bd.edu.seu.libraryssystem.services.UserService;
import bd.edu.seu.libraryssystem.utilities.DBSingleton;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Controller
public class AuthenticationController {

    private final UserService userService;

    AuthenticationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("login")
    public String login(Model model) {
        model.addAttribute("dto", new LoginDto("", ""));
        return "login";
    }

    @PostMapping("login")
    public String doLogin(@ModelAttribute LoginDto dto, HttpSession session, Model model) {
        System.out.println(dto.toString());
        User user = userService.get(dto.email());

        if (user == null) {
            return "redirect:/login?failed";
        }

        if(dto.password().equals(user.getPassword())) {
            session.setAttribute("name", user.getFullName());
            System.out.println(user.getFullName());
            return "redirect:/";
        }
        else {
            return "redirect:/login?failed";
        }
    }

    @GetMapping("register")
    public String register(Model model){
        model.addAttribute("dto", new RegisterDto("", "", "", "",""));
        return "register";
    }

    @PostMapping("register")
    public String doRegister(@ModelAttribute RegisterDto dto){
        System.out.println(dto.toString());
        return "redirect:login";
    }
}
