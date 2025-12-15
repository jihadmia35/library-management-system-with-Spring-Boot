package bd.edu.seu.libraryssystem.repository;

import bd.edu.seu.libraryssystem.models.Members;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface MembersServiceRepository extends JpaRepository<Members, Integer> {
    @Query("SELECT COUNT(m) FROM Members m")
    int countMembers();
}
