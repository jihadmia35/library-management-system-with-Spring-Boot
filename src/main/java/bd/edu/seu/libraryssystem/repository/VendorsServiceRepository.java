package bd.edu.seu.libraryssystem.repository;

import bd.edu.seu.libraryssystem.models.Vendors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface VendorsServiceRepository extends JpaRepository<Vendors, Integer> {
    Optional<Vendors> findByName(String name);
}
