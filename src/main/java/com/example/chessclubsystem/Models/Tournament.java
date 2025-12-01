package com.example.chessclubsystem.Models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity
public class Tournament {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Tournament name cannot be empty")
    private String name;

    @NotBlank(message = "Type cannot be empty")
    @Pattern(regexp = "^(BLITZ|RAPID|BULLET)$",message = "type must be BLITZ, RAPID or BULLET")
    private String type;

    @NotNull(message = "Date cannot be empty")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    @NotNull(message = "Max players cannot be null")
    @Min(value = 2, message = "Minimum 2 players required")
    private Integer maxPlayers;

    @NotNull(message = "Creator ID cannot be null")
    private Integer createdBy;
}