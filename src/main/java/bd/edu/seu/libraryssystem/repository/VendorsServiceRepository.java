package bd.edu.seu.libraryssystem.repository;

import bd.edu.seu.libraryssystem.models.Vendors;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VendorsServiceRepository extends JpaRepository<Vendors, Integer> {
    Optional<Vendors> findByName(String name);
}
