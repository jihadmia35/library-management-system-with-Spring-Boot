package bd.edu.seu.libraryssystem.services;

import bd.edu.seu.libraryssystem.dto.BookDto;
import bd.edu.seu.libraryssystem.models.Books;
import bd.edu.seu.libraryssystem.models.Vendors;
import bd.edu.seu.libraryssystem.repository.BooksServiceRepository;
import bd.edu.seu.libraryssystem.repository.VendorsServiceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class BooksService {

    private final BooksServiceRepository booksRepo;
    private final VendorsServiceRepository vendorsRepo;

    public BooksService(BooksServiceRepository booksRepo,
                        VendorsServiceRepository vendorsRepo) {
        this.booksRepo = booksRepo;
        this.vendorsRepo = vendorsRepo;
    }

    public List<Books> getBooks() {
        return booksRepo.findAll();
    }

    public void addBook(BookDto bookDto) {

        Vendors vendor = vendorsRepo.findByName(bookDto.vendor())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        Books book = new Books();
        book.setTitle(bookDto.title());
        book.setAuthor(bookDto.author());
        book.setCategory(bookDto.category());
        book.setPrice(Double.parseDouble(bookDto.price()));
        book.setStatus("AVAILABLE");
        book.setVendors(vendor);

        booksRepo.save(book);
    }

    public void updateBook(BookDto bookDto) {

        Books book = booksRepo.findById(bookDto.id())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Vendors vendor = vendorsRepo.findByName(bookDto.vendor())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        book.setTitle(bookDto.title());
        book.setAuthor(bookDto.author());
        book.setCategory(bookDto.category());
        book.setPrice(Double.parseDouble(bookDto.price()));
        book.setVendors(vendor);

        booksRepo.save(book);
    }

    public void deleteBook(int id) {
        booksRepo.deleteById(id);
    }
}
