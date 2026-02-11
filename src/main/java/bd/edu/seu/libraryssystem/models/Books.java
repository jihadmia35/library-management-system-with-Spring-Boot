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
@Table(name = "books")
public class Books {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private String author;
    private String category;
    private Double price;
    private String status;

    @ManyToOne
    @JoinColumn(name = "vendor_id")
    private Vendors vendors;

    @OneToMany(mappedBy = "books")
    private List<IssuedBooks> issuedBooks;

    public Books(String title, String author, String category, Double price, String status, Vendors vendors,
            List<IssuedBooks> issuedBooks) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.status = status;
        this.vendors = vendors;
        this.issuedBooks = issuedBooks;
    }
}
