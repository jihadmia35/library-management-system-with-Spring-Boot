package bd.edu.seu.libraryssystem.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "issued_books")
public class IssuedBooks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "book_id")
    Books books;

    @ManyToOne
    @JoinColumn(name = "member_id")
    Members member;

    private String issued_date;
    private String return_due_date;
    private String returned_at;
    private String status;
    private double lateFee;

    public IssuedBooks(Books books, Members member, String issued_date, String return_due_date, String returned_at,
            String status, double lateFee) {
        this.books = books;
        this.member = member;
        this.issued_date = issued_date;
        this.return_due_date = return_due_date;
        this.returned_at = returned_at;
        this.status = status;
        this.lateFee = lateFee;
    }
}
