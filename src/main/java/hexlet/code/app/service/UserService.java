package hexlet.code.app.service;

import hexlet.code.app.dto.user.UserDTO;
import hexlet.code.app.dto.user.UserResponseDTO;
import hexlet.code.app.model.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserResponseDTO> findAll();
    UserResponseDTO findById(Long id);
    Optional<User> findByEmail(String email);
    UserResponseDTO create(UserDTO dto);
    UserResponseDTO update(UserDTO dto, Long id);
    void deleteById(Long id);
}
