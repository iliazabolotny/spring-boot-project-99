package hexlet.code.service;

import hexlet.code.dto.user.UserCreateDTO;
import hexlet.code.dto.user.UserResponseDTO;
import hexlet.code.dto.user.UserUpdateDTO;
import hexlet.code.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserResponseDTO> findAll();
    UserResponseDTO findById(Long id);
    Optional<User> findByEmail(String email);
    UserResponseDTO create(UserCreateDTO dto);
    UserResponseDTO update(UserUpdateDTO dto, Long id);
    void deleteById(Long id);
}
