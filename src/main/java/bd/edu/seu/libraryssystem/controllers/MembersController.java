package bd.edu.seu.libraryssystem.controllers;

import bd.edu.seu.libraryssystem.dto.MembersDto;
import bd.edu.seu.libraryssystem.models.IssuedBooks;
import bd.edu.seu.libraryssystem.models.Members;
import bd.edu.seu.libraryssystem.services.MembersService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MembersController {

    private MembersService membersService;
    MembersController(MembersService membersService){
        this.membersService = membersService;
    }

    // Page: List of Members
    @GetMapping("/members")
    public String members(Model model, HttpSession session){
        if(session.getAttribute("name") == null) {
            return "redirect:/login";
        }
        List<Members> membersList = membersService.loadMembers();
        model.addAttribute("membersList", membersList);
        // Empty DTO for the 'Add Member' modal
        model.addAttribute("dto", new MembersDto(null, "", "", ""));
        return "members";
    }

    // Action: Save (Create or Update)
    @PostMapping("/members/save")
    public String saveMember(@ModelAttribute MembersDto dto){
        // If ID exists, it's an edit. If null, it's new.
        if (dto.id() != null && dto.id() > 0) {
            membersService.updateMember(dto);
        } else {
            membersService.addMembers(dto);
        }
        return "redirect:/members";
    }

    // Action: Delete
    @GetMapping("/members/delete/{id}")
    public String deleteMember(@PathVariable int id){
        membersService.deleteMember(id);
        return "redirect:/members";
    }

    // Page: Student Profile
    @GetMapping("/members/profile/{id}")
    public String memberProfile(@PathVariable int id, Model model){
        // 1. Get Member Details
        Members member = membersService.getMemberById(id);

        // 2. Get Issued Books History (Using your model)
        List<IssuedBooks> issuedBooks = membersService.getIssuedBooksByMemberId(id);

        // 3. Get Total Fines
        double totalFines = membersService.getTotalFines(id);

        model.addAttribute("member", member);
        model.addAttribute("issuedBooks", issuedBooks);
        model.addAttribute("totalFines", totalFines);

        return "student_profile";
    }
}

