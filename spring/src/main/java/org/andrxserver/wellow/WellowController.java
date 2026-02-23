package org.andrxserver.wellow;

import org.andrxserver.wellow.database.schemas.User;
import org.andrxserver.wellow.requestDtos.UserDto;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/api/auth")
public class WellowController {

    @PostMapping("/register")
    public ResponseEntity<String> handleRegistration(@ModelAttribute UserDto userDto) {
        try {
            User newUser = new User();
            newUser.setUsername(userDto.getUsername());
            String hashed = BCrypt.hashpw(userDto.getPassword(), BCrypt.gensalt());
            newUser.setPasswordHash(hashed);
            WellowApplication.userManager.registerUser(newUser);

            return ResponseEntity.ok("User registered successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(409).body("Username already exists");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> handleLogin(@ModelAttribute UserDto userDto) {
        Optional<User> dbUser = WellowApplication.userManager.findUserByUsername(userDto.getUsername());

        if(dbUser.isEmpty()) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
        boolean matches = BCrypt.checkpw(userDto.getPassword(), dbUser.get().getPasswordHash());
        if(matches) return ResponseEntity.ok("Login successful");
        else return ResponseEntity.status(401).body("Invalid username or password");
    }
}
