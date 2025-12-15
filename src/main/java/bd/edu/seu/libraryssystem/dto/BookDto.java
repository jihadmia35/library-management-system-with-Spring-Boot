package bd.edu.seu.libraryssystem.dto;

// Added Integer id (can be null for new books)
public record BookDto(Integer id, String title, String author, String price, String category, String vendor) {
}