package bd.edu.seu.libraryssystem.controllers;

import bd.edu.seu.libraryssystem.dto.VendorDto;
import bd.edu.seu.libraryssystem.models.Vendors;
import bd.edu.seu.libraryssystem.services.VendorService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class VendorsController {

    private final VendorService vendorService;
    VendorsController(VendorService vendorService){
        this.vendorService = vendorService;
    }

    @GetMapping("vendors")
    public String vendors(Model model,  HttpSession session){
        if(session.getAttribute("name") == null) {
            return "redirect:/login";
        }
        List<Vendors> vendorsList = vendorService.loadVendors();
        model.addAttribute("vendorsList", vendorsList);
        model.addAttribute("dto", new VendorDto("", "", "",""));

        model.addAttribute("vendor", new Vendors());
        return "vendors";
    }

    @PostMapping("vendors")
    public String addVendors(@ModelAttribute VendorDto dto){
        vendorService.addVendor(dto);
        return "redirect:/vendors";
    }

    @PostMapping("vendors/update")
    public String updateVendor(@ModelAttribute Vendors vendor){
        vendorService.updateVendor(vendor);
        return "redirect:/vendors";
    }

    @GetMapping("vendors/delete")
    public String deleteVendor(@RequestParam int id){
        vendorService.deleteVendor(id);
        return "redirect:/vendors";
    }
}