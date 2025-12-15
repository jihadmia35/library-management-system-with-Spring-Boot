package bd.edu.seu.libraryssystem.services;

import bd.edu.seu.libraryssystem.dto.DashboardDto;
import bd.edu.seu.libraryssystem.repository.BooksServiceRepository;
import bd.edu.seu.libraryssystem.repository.IssuedBooksServiceRepository;
import bd.edu.seu.libraryssystem.repository.MembersServiceRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {

    private final BooksServiceRepository booksRepo;
    private final MembersServiceRepository membersRepo;
    private final IssuedBooksServiceRepository issuedRepo;

    public DashboardService(BooksServiceRepository booksRepo,
                            MembersServiceRepository membersRepo,
                            IssuedBooksServiceRepository issuedRepo) {
        this.booksRepo = booksRepo;
        this.membersRepo = membersRepo;
        this.issuedRepo = issuedRepo;
    }

    public DashboardDto getDashboardStats() {

        int books = booksRepo.countBooks();
        int members = membersRepo.countMembers();
        int issued = issuedRepo.countActiveIssues();
        double fines = issuedRepo.sumLateFees();

        List<String> catLabels = new ArrayList<>();
        List<Integer> catData = new ArrayList<>();

        List<Object[]> categories = booksRepo.countByCategory();
        for (Object[] row : categories) {
            catLabels.add((String) row[0]);
            catData.add(((Long) row[1]).intValue());
        }

        return new DashboardDto(books, members, issued, fines, catLabels, catData);
    }
}
