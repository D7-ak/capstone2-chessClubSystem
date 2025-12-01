package com.example.chessclubsystem.Services;

import com.example.chessclubsystem.Models.Tournament;
import com.example.chessclubsystem.Models.TournamentEntry;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.TournamentEntryRepo;
import com.example.chessclubsystem.Repo.TournamentRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TournamentEntryService {

    private final TournamentEntryRepo entryRepo;
    private final TournamentRepo tournamentRepo;
    private final UserRepo userRepo;

    public List<TournamentEntry> getAllEntries() {
        return entryRepo.findAll();
    }

    public String addEntry(TournamentEntry entry) {

        User user = userRepo.findUsersById(entry.getUserId());
        if (user == null) {
            return "User not found";
        }

        Tournament tournament = tournamentRepo.findTournamentById(entry.getTournamentId());
        if (tournament == null) {
            return "Tournament not found";
        }

        // Check if already joined
        List<TournamentEntry> entries = entryRepo.findTournamentEntryByTournamentId(entry.getTournamentId());
        for (TournamentEntry e : entries) {
            if (e.getUserId().equals(entry.getUserId())) {
                return "User already joined this tournament";
            }
        }

        // Check capacity
        if (entries.size() >= tournament.getMaxPlayers()) {
            return "Tournament is full";
        }

        entry.setRegisteredAt(LocalDate.now());
        entryRepo.save(entry);

        return "Player registered into tournament successfully";
    }

    public String deleteEntry(Integer id) {

        TournamentEntry entry = entryRepo.findTournamentEntryById(id);
        if (entry == null) {
            return "Entry not found";
        }

        entryRepo.delete(entry);
        return "Tournament entry deleted successfully";
    }

    public TournamentEntry getEntryById(Integer id) {
        return entryRepo.findTournamentEntryById(id);
    }

    public List<TournamentEntry> getEntriesByTournament(Integer tournamentId) {
        return entryRepo.findTournamentEntryByTournamentId(tournamentId);
    }

    public List<TournamentEntry> getEntriesByUser(Integer userId) {
        return entryRepo.findTournamentEntryByUserId(userId);
    }
}
