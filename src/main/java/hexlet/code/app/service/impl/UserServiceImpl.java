package hexlet.code.app.service.impl;

import hexlet.code.app.dto.user.UserDTO;
import hexlet.code.app.dto.user.UserResponseDTO;
import hexlet.code.app.exception.ResourceNotFoundException;
import hexlet.code.app.model.User;
import hexlet.code.app.repository.UserRepository;
import hexlet.code.app.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<UserResponseDTO> findAll() {
        return userRepository.findAll().stream().map(u-> new UserResponseDTO(u.getId(), u.getFirstName(), u.getLastName(), u.getEmail(), u.getCreatedAt())).collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO findById(Long id) {
        var u = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with " + id + " not found"));
        return new UserResponseDTO(u.getId(), u.getFirstName(), u.getLastName(), u.getEmail(), u.getCreatedAt());
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public UserResponseDTO create(UserDTO dto) {
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(user);
        return new UserResponseDTO(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail(), user.getCreatedAt());
    }

    @Override
    public UserResponseDTO update(UserDTO dto, Long id) {
        var u = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with " + id + " not found"));
        if (dto.getPassword() != null) {
            dto.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        u.setEmail(dto.getEmail());
        u.setLastName(dto.getLastName());
        u.setFirstName(dto.getEmail());
        userRepository.save(u);
        return new UserResponseDTO(u.getId(), u.getFirstName(), u.getLastName(), u.getEmail(), u.getCreatedAt());
    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
}
