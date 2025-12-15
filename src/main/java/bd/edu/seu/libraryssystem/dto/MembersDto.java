package bd.edu.seu.libraryssystem.dto;

// We use Integer for id so it can be null (indicating a new member)
public record MembersDto(Integer id, String name, String email, String phone) {
}