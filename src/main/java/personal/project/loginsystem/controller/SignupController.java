package personal.project.loginsystem.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import personal.project.loginsystem.dto.SignupRequest;
import personal.project.loginsystem.service.RegistrationService;
import org.springframework.http.ResponseEntity;

@RequestMapping("api/auth")
@RestController
public class SignupController {

    private final RegistrationService registrationService;

    public SignupController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> register(@Valid @RequestBody SignupRequest signupRequest) {
        registrationService.registerUser(signupRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body("User successfully created");
    }

}
