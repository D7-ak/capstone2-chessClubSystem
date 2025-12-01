package com.example.chessclubsystem.Controllers;


import com.example.chessclubsystem.ApiResponse.ApiResponse;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Services.EmailService;
import com.example.chessclubsystem.Services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;
    private final EmailService emailService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.status(200).body(users);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        String message = userService.addUser(user);
        if (message.contains("cannot") || message.contains("exists")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        if(user.getRole().equals("PLAYER")){
            emailService.sendEmail(user.getEmail(),
                    "Welcome to Chess Club!",
                    "Your account has been created successfully");
        }else if(user.getRole().equals("COACH")){
            emailService.sendEmail(user.getEmail(),
                    "Welcome to Chess Club!",
                    "Please provide the required documents to activate your account\n" +
                            "1.your passport\n2.your picture\n3.your FIDE id" +
                            "\nactivating your account will take from 1-5 days   ");
        }
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,
                                        @Valid @RequestBody User user,
                                        Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        String message = userService.updateUser(id, user);

        if (message.contains("not found") ||
                message.contains("exists") ||
                message.contains("Cannot")) {

            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {

        String message = userService.deleteUser(id);

        if (message.contains("not found")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        return ResponseEntity.status(200).body(user);
    }

    @GetMapping("/email")
    public ResponseEntity<?> getByEmail(@RequestParam String email) {
        User user = userService.getUserByEmail(email);
        if (user == null) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        return ResponseEntity.status(200).body(user);
    }

    @PutMapping("/accept/{adminId}/{coachEmail}")
    public ResponseEntity<?> acceptCoach(@PathVariable Integer adminId,@PathVariable String coachEmail){
        String message = userService.acceptCoach(adminId, coachEmail);
        if (message.contains("only admin") ||
                message.contains("not found") ||
                message.contains("not applying")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        emailService.sendEmail(
                coachEmail,
                "Coach Role Approved",
                "Your request to become a coach has been accepted by the admin."
        );
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }
}