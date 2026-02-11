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
@Table(name = "vendors")
public class Vendors {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String contactPerson;
    private String email;
    private String phone;

    @OneToMany(mappedBy = "vendors", fetch = FetchType.EAGER, orphanRemoval = true)
    List<Books> books;

    public Vendors(String name, String contactPerson, String email, String phone, List<Books> books) {
        this.name = name;
        this.contactPerson = contactPerson;
        this.email = email;
        this.phone = phone;
        this.books = books;
    }
}
