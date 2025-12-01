package com.example.chessclubsystem.Controllers;


import com.example.chessclubsystem.ApiResponse.ApiResponse;
import com.example.chessclubsystem.Models.Match;
import com.example.chessclubsystem.Services.ChatGPTService;
import com.example.chessclubsystem.Services.EmailService;
import com.example.chessclubsystem.Services.MatchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/match")
public class MatchController {

    private final MatchService matchService;
    private final EmailService emailService;
    private final ChatGPTService chatGPTService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMatches() {
        List<Match> matches = matchService.getAllMatches();
        return ResponseEntity.status(200).body(matches);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMatch(@Valid @RequestBody Match match, Errors errors) {

        if (errors.hasErrors()) {
            String msg = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(msg));
        }

        String message = matchService.addMatch(match);

        if (message.contains("not found") || message.contains("himself")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMatch(@PathVariable Integer id,
                                         @Valid @RequestBody Match match,
                                         Errors errors) {
        if (errors.hasErrors()) {
            String msg = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(msg));
        }

        String message = matchService.updateMatch(id, match);

        if (message.contains("not found")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMatch(@PathVariable Integer id) {

        String message = matchService.deleteMatch(id);

        if (message.contains("not found")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getMatchById(@PathVariable Integer id) {

        Match match = matchService.getMatchById(id);
        if (match == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Match not found"));
        }

        return ResponseEntity.status(200).body(match);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getMatchesForUser(@PathVariable Integer userId) {
        List<Match> matches = matchService.getMatchesForUser(userId);
        if (matches.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No matches found for this user"));
        }
        return ResponseEntity.status(200).body(matches);
    }

    @PostMapping("/analyze/{userId}")
    public ResponseEntity<?> analyzeMatches(@PathVariable Integer userId) {
        String message = matchService.analyzeUserAndEmail(userId);
        if (message.contains("not found") || message.contains("No matches")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

}