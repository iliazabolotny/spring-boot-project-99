package hexlet.code.controller;

import hexlet.code.dto.user.UserCreateDTO;
import hexlet.code.dto.user.UserUpdateDTO;
import hexlet.code.model.User;
import hexlet.code.repository.UserRepository;
import net.datafaker.Faker;
import org.instancio.Instancio;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.instancio.Select;
import org.springframework.http.MediaType;
import static net.javacrumbs.jsonunit.assertj.JsonAssertions.assertThatJson;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.security.test.context.support.WithMockUser;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser
public class UsersControllerTest {
    @Autowired private MockMvc mockMvc;

    private final Faker faker = new Faker();

    @Autowired private UserRepository userRepository;

    @Autowired private ObjectMapper om;

    @Test
    public void testIndex() throws Exception {
//        var testUser = Instancio.of(User.class)
//                .ignore(Select.field(User::getId))
//                .supply(Select.field(User::getEmail), () -> faker.internet().emailAddress())
//                .supply(Select.field(User::getFirstName), () -> faker.lorem().word())
//                .supply(Select.field(User::getLastName), () -> faker.lorem().word())
//                .supply(Select.field(User::getPassword), () -> faker.credentials().password())
//                .create();
//        userRepository.save(testUser);
//        var response = mockMvc.perform(get("/api/users"))
//                .andExpect(status().isOk())
//                .andReturn()
//                .getResponse();
//        var body = response.getContentAsString();
//        assertThatJson(body).isArray();
    }

    @Test
    public void testShow() throws Exception {
//        var testUser = Instancio.of(User.class)
//                        .ignore(Select.field(User::getId))
//                        .supply(Select.field(User::getEmail), () -> faker.internet().emailAddress())
//                        .supply(Select.field(User::getFirstName), () -> faker.lorem().word())
//                        .supply(Select.field(User::getLastName), () -> faker.lorem().word())
//                        .supply(Select.field(User::getPassword), () -> faker.credentials().password())
//                        .create();
//        userRepository.save(testUser);
//
//        var response = mockMvc.perform(get("/api/users/" + testUser.getId()))
//                .andExpect(status().isOk())
//                .andReturn()
//                .getResponse();
//        var body = response.getContentAsString();
//
//        assertThatJson(body).and(
//                v -> v.node("email").isEqualTo(testUser.getEmail()),
//                v -> v.node("firstName").isEqualTo(testUser.getFirstName()),
//                v -> v.node("lastName").isEqualTo(testUser.getLastName())
//        );
    }

    @Test
    public void testCreate() throws Exception {
//        var testUser = new UserCreateDTO();
//        testUser.setFirstName(faker.lorem().word());
//        testUser.setLastName(faker.lorem().word());
//        testUser.setEmail(faker.internet().emailAddress());
//        testUser.setPassword("password123");
//
//        var request = post("/api/users")
//                .with(csrf())
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(om.writeValueAsString(testUser));
//
//        var response = mockMvc.perform(request)
//                .andExpect(status().isCreated())
//                .andReturn()
//                .getResponse();
//
//        var body = response.getContentAsString();
//
//        assertThatJson(body).and(
//                v -> v.node("email").isEqualTo(testUser.getEmail()),
//                v -> v.node("firstName").isEqualTo(testUser.getFirstName()),
//                v -> v.node("lastName").isEqualTo(testUser.getLastName())
//        );
//
//        var id = om.readTree(body).path("id").asLong();
//        assertThat(userRepository.existsById(id)).isTrue();
    }

    @Test
    public void testUpdate() throws Exception {
//        var testUser = Instancio.of(User.class)
//                .ignore(Select.field(User::getId))
//                .supply(Select.field(User::getEmail), () -> faker.internet().emailAddress())
//                .supply(Select.field(User::getFirstName), () -> faker.lorem().word())
//                .supply(Select.field(User::getLastName), () -> faker.lorem().word())
//                .supply(Select.field(User::getPassword), () -> faker.credentials().password())
//                .create();
//        userRepository.save(testUser);

//        var dto = new UserUpdateDTO();
//        dto.setFirstName(JsonNullable.of("UserFirstName"));
//        dto.setLastName(JsonNullable.of("UserLastName"));
//        dto.setEmail(JsonNullable.of("user@gmail.com"));
//        dto.setPassword(JsonNullable.of("password1"));
//        var request = put("/api/users/" + testUser.getId())
//                .with(csrf())
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(om.writeValueAsString(dto));
//
//        mockMvc.perform(request)
//                .andExpect(status().isOk());
//
//        var foundUser = userRepository.findById(testUser.getId());
//        assertThat(foundUser.isPresent()).isTrue();
//        assertThat(foundUser.get().getFirstName()).isEqualTo(dto.getFirstName().get());
//        assertThat(foundUser.get().getLastName()).isEqualTo(dto.getLastName().get());
//        assertThat(foundUser.get().getEmail()).isEqualTo(dto.getEmail().get());
    }

    @Test
    public void testDelete() throws Exception {
//        var testUser = Instancio.of(User.class)
//                .ignore(Select.field(User::getId))
//                .supply(Select.field(User::getEmail), () -> faker.internet().emailAddress())
//                .supply(Select.field(User::getFirstName), () -> faker.lorem().word())
//                .supply(Select.field(User::getLastName), () -> faker.lorem().word())
//                .supply(Select.field(User::getPassword), () -> faker.credentials().password())
//                .create();
//        userRepository.save(testUser);
//        mockMvc.perform(delete("/api/users/" + testUser.getId()).with(csrf()))
//                .andExpect(status().isNoContent());
//        assertThat(userRepository.existsById(testUser.getId())).isFalse();
    }
}
