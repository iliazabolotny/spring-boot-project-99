package hexlet.code.app.component;

import hexlet.code.app.dto.user.UserDTO;
import hexlet.code.app.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class DataInitializer implements ApplicationRunner {
    @Autowired
    private final UserService userService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        var email = "hexlet@example.com";
        if (userService.findByEmail(email).isPresent()) {
            return;
        }

        var admin = new UserDTO();
        admin.setEmail(email);
        admin.setPassword("qwerty");
        userService.create(admin);
    }
}
