package bd.edu.seu.libraryssystem.repository;

import bd.edu.seu.libraryssystem.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserServiceRepository extends JpaRepository<User, Integer> {
    User findByEmail(String email);
}
