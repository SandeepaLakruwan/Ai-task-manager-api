package lk.sandeepa.aitaskmanager.controller;

import lk.sandeepa.aitaskmanager.entity.User;
import lk.sandeepa.aitaskmanager.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        return ResponseEntity.ok(userService.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        String token = userService.login(request.username(), request.password());
        return ResponseEntity.ok(token);
    }
}

record LoginRequest(String username, String password) {}