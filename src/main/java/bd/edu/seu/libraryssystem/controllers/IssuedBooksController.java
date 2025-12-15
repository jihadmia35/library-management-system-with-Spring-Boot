package bd.edu.seu.libraryssystem.controllers;

import bd.edu.seu.libraryssystem.models.Books;
import bd.edu.seu.libraryssystem.models.IssuedBooks;
import bd.edu.seu.libraryssystem.models.Members;
import bd.edu.seu.libraryssystem.services.BooksService;
import bd.edu.seu.libraryssystem.services.IssuedBooksService;
import bd.edu.seu.libraryssystem.services.MembersService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.List;

@Controller
public class IssuedBooksController {

    private final IssuedBooksService issuedBooksService;
    private final MembersService membersService;
    private final BooksService booksService;
    public IssuedBooksController(IssuedBooksService issuedBooksService, MembersService membersService, BooksService booksService) {
        this.issuedBooksService = issuedBooksService;
        this.membersService = membersService;
        this.booksService = booksService;
    }

    @GetMapping("issued")
    public String issued(Model model, HttpSession session) {
        if(session.getAttribute("name") == null) {
            return "redirect:/login";
        }
        List<Members> membersList = membersService.loadMembers();
        List<IssuedBooks> issuedBooks = issuedBooksService.getIssuedBooks();
        List<Books> booksList = booksService.getBooks();
        model.addAttribute("issuedBooksList", issuedBooks);
        model.addAttribute("membersList", membersList);
        model.addAttribute("booksList", booksList);
//        for(IssuedBooks issuedBook : issuedBooks){
//            System.out.println(issuedBook);
//        }
        return "issued";
    }

    @PostMapping("issued")
    public String issueBook(@RequestParam("book_id") int bookId, @RequestParam("member_id") int memberId, @RequestParam("return_due_date") String dueDate) {
        issuedBooksService.addIssue(bookId, memberId, dueDate);
        return "redirect:/issued";
    }

    @PostMapping("/issued/return")
    public String returnBook(@RequestParam("issue_id") int issueId) {
        issuedBooksService.returnBook(issueId);
        return "redirect:/issued";
    }

}

