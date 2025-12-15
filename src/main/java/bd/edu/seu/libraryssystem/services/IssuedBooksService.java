package bd.edu.seu.libraryssystem.services;

import bd.edu.seu.libraryssystem.models.Books;
import bd.edu.seu.libraryssystem.models.IssuedBooks;
import bd.edu.seu.libraryssystem.models.Members;
import bd.edu.seu.libraryssystem.repository.BooksServiceRepository;
import bd.edu.seu.libraryssystem.repository.IssuedBooksServiceRepository;
import bd.edu.seu.libraryssystem.repository.MembersServiceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssuedBooksService {

    private final IssuedBooksServiceRepository issuedRepo;
    private final BooksServiceRepository booksRepo;
    private final MembersServiceRepository membersRepo;

    public IssuedBooksService(IssuedBooksServiceRepository issuedRepo,
                              BooksServiceRepository booksRepo,
                              MembersServiceRepository membersRepo) {
        this.issuedRepo = issuedRepo;
        this.booksRepo = booksRepo;
        this.membersRepo = membersRepo;
    }

    @Transactional
    public void addIssue(int bookId, int memberId, String dueDate) {

        Books book = booksRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Members member = membersRepo.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        IssuedBooks issue = new IssuedBooks();
        issue.setBooks(book);
        issue.setMember(member);
        issue.setIssued_date(LocalDate.now().toString());
        issue.setReturn_due_date(dueDate);
        issue.setStatus("Issued");
        issue.setLateFee(0);

        issuedRepo.save(issue);
    }

    @Transactional
    public void returnBook(int issueId) {

        IssuedBooks issue = issuedRepo.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        issue.setStatus("Returned");
        issue.setReturned_at(LocalDate.now().toString());

        LocalDate due = LocalDate.parse(issue.getReturn_due_date());
        LocalDate today = LocalDate.now();

        if (today.isAfter(due)) {
            long daysLate = today.toEpochDay() - due.toEpochDay();
            issue.setLateFee(daysLate * 10);
        }

        issuedRepo.save(issue);
    }

    public List<IssuedBooks> getIssuedBooks() {
        return issuedRepo.findAll();
    }
}
