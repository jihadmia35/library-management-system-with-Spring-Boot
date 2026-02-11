package bd.edu.seu.libraryssystem.services;

import bd.edu.seu.libraryssystem.models.User;
import bd.edu.seu.libraryssystem.repository.UserServiceRepository;
import bd.edu.seu.libraryssystem.utilities.DBSingleton;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Service
public class UserService {
    private final UserServiceRepository userRepository;

    public UserService(UserServiceRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User get(String email) {
        return userRepository.findByEmail(email);
    }

    public void save(User user) {
        userRepository.save(user);
    }

}
