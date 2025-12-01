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

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name ="TrainingSession" )
public class TrainingSession {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Coach ID cannot be null")
    private Integer coachId;

    @NotBlank(message = "Topic cannot be empty")
    private String topic;

    @NotBlank(message = "Description cannot be empty")
    @Column(columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "Level cannot be empty")
    @Pattern(regexp = "(BEGINNER|INTERMEDIATE|ADVANCED)")
    private String level;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Date cannot be empty")
    private LocalDate date;

    @NotNull(message = "Capacity cannot be null")
    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;
}

