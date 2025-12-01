package com.example.chessclubsystem.Services;

import com.example.chessclubsystem.Models.Match;
import com.example.chessclubsystem.Models.PlayerRating;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.MatchRepo;
import com.example.chessclubsystem.Repo.PlayerRatingRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepo matchRepo;
    private final UserRepo userRepo;
    private final PlayerRatingRepo playerRatingRepo;
    private final ChatGPTService chatGPTService;
    private final EmailService emailService;

    public List<Match> getAllMatches() {
        return matchRepo.findAll();
    }

    public String addMatch(Match match) {
        User white = userRepo.findUsersById(match.getWhitePlayerId());
        if (white == null) {
            return "White player not found";
        }
        User black = userRepo.findUsersById(match.getBlackPlayerId());
        if (black == null) {
            return "Black player not found";
        }
        if (match.getWhitePlayerId().equals(match.getBlackPlayerId())) {
            return "Player cannot play against himself";
        }
        PlayerRating whiteRating = playerRatingRepo.findPlayerRatingByUserId(match.getWhitePlayerId());
        if (whiteRating == null) {
            return "White player has no rating record";
        }
        PlayerRating blackRating = playerRatingRepo.findPlayerRatingByUserId(match.getBlackPlayerId());
        if (blackRating == null) {
            return "Black player has no rating record";
        }
        switch (match.getResult()) {
            case "WHITE":
                whiteRating.setRating(whiteRating.getRating()+10);
                blackRating.setRating(blackRating.getRating()-10);
                break;
            case "BLACK":
                blackRating.setRating(blackRating.getRating()+ 10);
                whiteRating.setRating(whiteRating.getRating()-10);
                break;
            case "DRAW":
                whiteRating.setRating(whiteRating.getRating()+1);
                blackRating.setRating(blackRating.getRating()+1);
                break;
            default:
                return "Invalid match result";
        }
        playerRatingRepo.save(whiteRating);
        playerRatingRepo.save(blackRating);
        matchRepo.save(match);
        return "Match recorded successfully and ratings updated";
    }


    public String updateMatch(Integer id, Match newMatch) {
        Match old = matchRepo.findMatchById(id);
        if (old == null) {
            return "Match not found";
        }
        User white = userRepo.findUsersById(newMatch.getWhitePlayerId());
        if (white == null) {
            return "White player not found";
        }
        User black = userRepo.findUsersById(newMatch.getBlackPlayerId());
        if (black == null) {
            return "Black player not found";
        }
        old.setWhitePlayerId(newMatch.getWhitePlayerId());
        old.setBlackPlayerId(newMatch.getBlackPlayerId());
        old.setResult(newMatch.getResult());
        old.setMoves(newMatch.getMoves());
        matchRepo.save(old);
        return "Match updated successfully";
    }

    public String deleteMatch(Integer id) {
        Match match = matchRepo.findMatchById(id);
        if (match == null) {
            return "Match not found";
        }
        matchRepo.delete(match);
        return "Match deleted successfully";
    }

    public Match getMatchById(Integer id) {
        return matchRepo.findMatchById(id);
    }
    public List<Match> getMatchesForUser(Integer userId) {
        List<Match> white = matchRepo.findMatchByWhitePlayerId(userId);
        List<Match> black = matchRepo.findMatchByBlackPlayerId(userId);

        white.addAll(black);
        return white;
    }
    public String analyzeUserAndEmail(Integer userId) {
        User user = userRepo.findUsersById(userId);
        if (user == null) return "User not found";
        List<String> moves = matchRepo.findAllMovesByUser(userId);
        if (moves.isEmpty()) return "No matches found for this user";
        String combined = String.join("\n\n", moves);
        String prompt = """
        Analyze these game moves...
        %s
        """.formatted(combined);
        String analysis = chatGPTService.askChatGPT(prompt);
        emailService.sendEmail(user.getEmail(),
                "Your Chess Analysis Report",
                analysis);
        return "AI analysis sent to " + user.getEmail();
    }

}