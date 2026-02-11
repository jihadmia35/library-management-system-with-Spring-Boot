package bd.edu.seu.libraryssystem.repository;

import bd.edu.seu.libraryssystem.models.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface BooksServiceRepository extends JpaRepository<Books, Integer> {
    @Query("SELECT COUNT(b) FROM Books b")
    int countBooks();

    @Query("SELECT b.category, COUNT(b) FROM Books b GROUP BY b.category")
    List<Object[]> countByCategory();
}
