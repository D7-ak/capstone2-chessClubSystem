package com.example.chessclubsystem.Controllers;


import com.example.chessclubsystem.ApiResponse.ApiResponse;
import com.example.chessclubsystem.DTO.MoveRequest;
import com.example.chessclubsystem.DTO.OpeningRequest;
import com.example.chessclubsystem.DTO.PredictionRequest;
import com.example.chessclubsystem.Services.ChatGPTService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/ai")
public class AIController {

    private final ChatGPTService chatGPTService;

    @PostMapping("/suggest-move")
    public ResponseEntity<?> suggestMove(@RequestBody MoveRequest request) {
        String prompt = """
                You are a chess engine. Based on the following information:
                FEN: %s
                Moves Played: %s

                Return ONLY the best move in SAN notation (example: Nf3, Qxd5, O-O).
                """.formatted(request.getFen(), request.getMoves());
        String response = chatGPTService.askChatGPT(prompt);
        return ResponseEntity.status(200).body(new ApiResponse(response));
    }

    @PostMapping("/analyze")
    public ResponseEntity<?> analyzeGame(@RequestBody OpeningRequest request) {
        String prompt = """
                Analyze the following chess game in PGN format:
                %s

                Provide:
                - Major mistakes
                - Missed tactics
                - Best move improvements
                - Summary of who played better
                Keep the answer short and clear.
                """.formatted(request.getMoves());
        String response = chatGPTService.askChatGPT(prompt);
        return ResponseEntity.status(200).body(new ApiResponse(response));
    }

    @PostMapping("/opening")
    public ResponseEntity<?> detectOpening(@RequestBody OpeningRequest request) {
        String prompt = """
                Identify the chess opening from these moves:
                %s
                Return only:
                - Opening name
                - Variation (if known)
                """.formatted(request.getMoves());
        String response = chatGPTService.askChatGPT(prompt);
        return ResponseEntity.status(200).body(new ApiResponse(response));
    }

    @PostMapping("/predict")
    public ResponseEntity<?> predictWinner(@RequestBody PredictionRequest request) {

        String prompt = """
                Evaluate this chess position (FEN):
                %s

                Provide:
                - Win probability for White (in percent)
                - Win probability for Black (in percent)
                - Draw probability
                - One-sentence summary
                """.formatted(request.getFen());

        String response = chatGPTService.askChatGPT(prompt);

        return ResponseEntity.status(200).body(new ApiResponse(response));
    }

    @PostMapping("/explain-move")
    public ResponseEntity<?> explainMove(@RequestBody MoveRequest request) {
        String prompt = """
                Given this position (FEN):
                %s

                And the moves played:
                %s

                Explain the strategic idea behind the last move.
                Keep the explanation simple and understandable.
                """.formatted(request.getFen(), request.getMoves());
        String response = chatGPTService.askChatGPT(prompt);
        return ResponseEntity.status(200).body(new ApiResponse(response));
    }
}