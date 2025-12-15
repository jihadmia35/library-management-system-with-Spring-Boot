package bd.edu.seu.libraryssystem.repository;

import bd.edu.seu.libraryssystem.models.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BooksServiceRepository extends JpaRepository<Books, Integer> {
    @Query("SELECT COUNT(b) FROM Books b")
    int countBooks();

    @Query("SELECT b.category, COUNT(b) FROM Books b GROUP BY b.category")
    List<Object[]> countByCategory();
}
