package bd.edu.seu.libraryssystem.services;

import bd.edu.seu.libraryssystem.dto.MembersDto;
import bd.edu.seu.libraryssystem.models.IssuedBooks;
import bd.edu.seu.libraryssystem.models.Members;
import bd.edu.seu.libraryssystem.repository.IssuedBooksServiceRepository;
import bd.edu.seu.libraryssystem.repository.MembersServiceRepository;
import bd.edu.seu.libraryssystem.utilities.DBSingleton;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class MembersService {

    private final MembersServiceRepository membersRepository;
    private final IssuedBooksServiceRepository issuedBooksRepository;
    private final IssuedBooksService issuedBooksService;

    public MembersService(MembersServiceRepository membersRepository,
                          IssuedBooksServiceRepository issuedBooksRepository, IssuedBooksService issuedBooksService) {
        this.membersRepository = membersRepository;
        this.issuedBooksRepository = issuedBooksRepository;
        this.issuedBooksService = issuedBooksService;
    }

    public void addMembers(MembersDto dto) {
        Members member = new Members();
        member.setName(dto.name());
        member.setEmail(dto.email());
        member.setPhone(dto.phone());
        member.setStatus("ACTIVE");

        membersRepository.save(member);
    }

    public void updateMember(MembersDto dto) {

        Members member = membersRepository.findById(dto.id())
                .orElseThrow(() -> new RuntimeException("Member not found"));

        member.setName(dto.name());
        member.setEmail(dto.email());
        member.setPhone(dto.phone());

        membersRepository.save(member);
    }

    public void deleteMember(int id) {
        membersRepository.deleteById(id);
    }

    public Members getMemberById(int id) {
        return membersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found"));
    }

    public List<Members> loadMembers() {
        return membersRepository.findAll();
    }

    public List<IssuedBooks> getIssuedBooksByMemberId(int memberId) {
        return issuedBooksRepository.findByMemberId(memberId);
    }

    public double getTotalFines(int memberId) {
        return issuedBooksRepository.getTotalFineByMember(memberId);
    }
}