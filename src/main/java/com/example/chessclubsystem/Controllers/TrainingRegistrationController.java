package com.example.chessclubsystem.Controllers;

import com.example.chessclubsystem.ApiResponse.ApiResponse;
import com.example.chessclubsystem.Models.TrainingRegistration;
import com.example.chessclubsystem.Services.TrainingRegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/registration")
public class TrainingRegistrationController {

    private final TrainingRegistrationService regService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllRegistrations() {
        List<TrainingRegistration> regs = regService.getAllRegistrations();
        return ResponseEntity.status(200).body(regs);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addRegistration(@Valid @RequestBody TrainingRegistration reg,
                                             Errors errors) {

        if (errors.hasErrors()) {
            String msg = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(msg));
        }

        String message = regService.addRegistration(reg);

        if (message.contains("not found") ||
                message.contains("full") ||
                message.contains("already")) {

            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRegistration(@PathVariable Integer id) {

        String message = regService.deleteRegistration(id);

        if (message.contains("not found")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getRegistrationById(@PathVariable Integer id) {

        TrainingRegistration reg = regService.getRegistrationById(id);

        if (reg == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Registration not found"));
        }

        return ResponseEntity.status(200).body(reg);
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<?> getRegistrationsBySession(@PathVariable Integer sessionId) {

        List<TrainingRegistration> regs = regService.getRegistrationsBySession(sessionId);

        if (regs.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No registrations found for this session"));
        }

        return ResponseEntity.status(200).body(regs);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getRegistrationsByUser(@PathVariable Integer userId) {

        List<TrainingRegistration> regs = regService.getRegistrationsByUser(userId);

        if (regs.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("User not registered in any training session"));
        }

        return ResponseEntity.status(200).body(regs);
    }
}
