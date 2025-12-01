package com.example.chessclubsystem.DTO;

import lombok.Data;

@Data
public class MoveRequest {
    private String fen;
    private String moves;
}
