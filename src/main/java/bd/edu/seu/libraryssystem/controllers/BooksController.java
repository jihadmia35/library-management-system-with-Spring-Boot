package bd.edu.seu.libraryssystem.controllers;

import bd.edu.seu.libraryssystem.dto.BookDto;
import bd.edu.seu.libraryssystem.models.Books;
import bd.edu.seu.libraryssystem.models.Vendors;
import bd.edu.seu.libraryssystem.services.BooksService;
import bd.edu.seu.libraryssystem.services.VendorService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class BooksController {

    private final BooksService booksService;
    private final VendorService vendorService;

    BooksController(BooksService booksService, VendorService vendorService) {
        this.booksService = booksService;
        this.vendorService = vendorService;
    }


    @PostMapping("books/update")
    public String updateBook(@ModelAttribute BookDto dto) {
        booksService.updateBook(dto);
        return "redirect:/books";
    }

    @PostMapping("books")
    public String saveBook(@ModelAttribute BookDto dto){
        booksService.addBook(dto);
        return "redirect:/books";
    }

    @GetMapping("books/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        booksService.deleteBook(id);
        return "redirect:/books";
    }

    @GetMapping("books")
    public String books(Model model, HttpSession session) {
        if(session.getAttribute("name") == null){
            return "redirect:/login";
        }
        List<Books> booksList = booksService.getBooks();
        List<Vendors> vendorsList = vendorService.loadVendors();
        model.addAttribute("booksList", booksList);
        model.addAttribute("vendorList", vendorsList);

        model.addAttribute("dto", new BookDto(null, "", "", "", "", ""));
        return "books";
    }
}
