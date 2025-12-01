package com.example.chessclubsystem.Controllers;


import com.example.chessclubsystem.ApiResponse.ApiResponse;
import com.example.chessclubsystem.Models.PlayerRating;
import com.example.chessclubsystem.Services.PlayerRatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/rating")
public class PlayerRatingController {

    private final PlayerRatingService ratingService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllRatings() {
        List<PlayerRating> ratings = ratingService.getAllRatings();
        return ResponseEntity.status(200).body(ratings);
    }

    @PostMapping("/init/{userId}")
    public ResponseEntity<?> initRating(@PathVariable Integer userId) {
        String message = ratingService.addRating(userId);
        if (message.contains("not found") || message.contains("already")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateRating(@PathVariable Integer id,
                                          @Valid @RequestBody PlayerRating rating,
                                          Errors errors) {

        if (errors.hasErrors()) {
            String msg = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(msg));
        }

        String message = ratingService.updateRating(id, rating);

        if (message.contains("not found")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRating(@PathVariable Integer id) {

        String message = ratingService.deleteRating(id);

        if (message.contains("not found")) {
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        return ResponseEntity.status(200).body(new ApiResponse(message));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Integer userId) {
        PlayerRating rating = ratingService.getByUserId(userId);
        if (rating == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Rating not found"));
        }
        return ResponseEntity.status(200).body(rating);
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<?> leaderboard() {
        return ResponseEntity.status(200).body(ratingService.getTopPlayers());
    }

}

