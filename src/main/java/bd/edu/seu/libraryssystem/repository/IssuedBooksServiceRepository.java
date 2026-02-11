package bd.edu.seu.libraryssystem.repository;

import bd.edu.seu.libraryssystem.models.IssuedBooks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface IssuedBooksServiceRepository extends JpaRepository<IssuedBooks, Integer> {
    List<IssuedBooks> findByMemberId(int memberId);

    @Query("SELECT COALESCE(SUM(i.lateFee), 0) FROM IssuedBooks i WHERE i.member.id = :memberId")
    double getTotalFineByMember(@Param("memberId") int memberId);

    @Query("SELECT COUNT(i) FROM IssuedBooks i WHERE i.status IN ('Issued','Overdue')")
    int countActiveIssues();

    @Query("SELECT COALESCE(SUM(i.lateFee), 0) FROM IssuedBooks i")
    double sumLateFees();

}
