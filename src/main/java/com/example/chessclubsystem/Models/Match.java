package com.example.chessclubsystem.Models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Matches")
public class Match {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "White player ID cannot be null")
    private Integer whitePlayerId;

    @NotNull(message = "Black player ID cannot be null")
    private Integer blackPlayerId;

    @NotBlank(message = "Result cannot be empty")
    @Pattern(regexp = "^(WHITE|BLACK|DRAW)$",message = "result must be 'WHITE', 'BLACK' or 'DRAW' ")
    private String result;

    @NotBlank(message = "Moves cannot be empty")
    private String moves;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate playedAt;
}

