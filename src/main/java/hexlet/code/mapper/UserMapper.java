package hexlet.code.mapper;

import hexlet.code.dto.user.UserCreateDTO;
import hexlet.code.dto.user.UserResponseDTO;
import hexlet.code.dto.user.UserUpdateDTO;
import hexlet.code.model.User;

import org.mapstruct.*;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

@Mapper(
        uses = {JsonNullableMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class UserMapper {

    @Autowired
    private PasswordEncoder passwordEncoder;

    public abstract User map(UserCreateDTO dto);

    public abstract UserResponseDTO map(User model);

    public abstract void update(UserUpdateDTO dto, @MappingTarget User model);

    @AfterMapping
    public void encryptPassword(UserCreateDTO dto, @MappingTarget User user) {
        var password = dto.getPassword();
        user.setPassword(passwordEncoder.encode(password));
    }

    @BeforeMapping
    public void encryptPassword(UserUpdateDTO dto) {
        if (dto.getPassword() != null && dto.getPassword().isPresent()) {
            var password = dto.getPassword().get();
            var encryptedPassword = passwordEncoder.encode(password);
            dto.setPassword(JsonNullable.of(encryptedPassword));
        }
    }
}