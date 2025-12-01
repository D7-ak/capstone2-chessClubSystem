package com.example.chessclubsystem.Models;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity
public class TrainingRegistration {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Session ID cannot be null")
    private Integer sessionId;

    @NotNull(message = "User ID cannot be null")
    private Integer userId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Date cannot be empty")
    private LocalDate registeredAt;
}
