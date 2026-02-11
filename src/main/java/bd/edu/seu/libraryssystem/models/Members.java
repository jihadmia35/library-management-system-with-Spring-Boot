package bd.edu.seu.libraryssystem.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "members")
public class Members {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    private String phone;
    private String status;

    @OneToMany(mappedBy = "member")
    List<IssuedBooks> issuedBooks;

    public Members(String name, String email, String phone, String status, List<IssuedBooks> issuedBooks) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.status = status;
        this.issuedBooks = issuedBooks;
    }
}
