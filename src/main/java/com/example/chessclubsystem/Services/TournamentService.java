package com.example.chessclubsystem.Services;


import com.example.chessclubsystem.Models.Tournament;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.TournamentRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TournamentService {

    private final TournamentRepo tournamentRepo;
    private final UserRepo userRepo;

    public List<Tournament> getAllTournaments() {
        return tournamentRepo.findAll();
    }

    public String addTournament(Tournament tournament) {

        User creator = userRepo.findUsersById(tournament.getCreatedBy());

        if (creator == null) {
            return "Creator (coach) not found";
        }

        if (!creator.getRole().equalsIgnoreCase("COACH")) {
            return "Only COACH can create a tournament";
        }
        if(!creator.getIsCoachActive()){
            return "coach account not activated yet";
        }

        tournamentRepo.save(tournament);
        return "Tournament created successfully";
    }

    public String updateTournament(Integer id, Tournament newTournament) {

        Tournament old = tournamentRepo.findTournamentById(id);
        if (old == null) {
            return "Tournament not found";
        }

        User creator = userRepo.findUsersById(newTournament.getCreatedBy());
        if (creator == null) {
            return "Creator (coach) not found";
        }

        if (!creator.getRole().equalsIgnoreCase("COACH")) {
            return "Only COACH can create a tournament";
        }
        if(!creator.getIsCoachActive()){
            return "coach account not activated yet";
        }

        old.setName(newTournament.getName());
        old.setType(newTournament.getType());
        old.setDate(newTournament.getDate());
        old.setMaxPlayers(newTournament.getMaxPlayers());
        tournamentRepo.save(old);
        return "Tournament updated successfully";
    }

    public String deleteTournament(Integer id) {

        Tournament tournament = tournamentRepo.findTournamentById(id);

        if (tournament == null) {
            return "Tournament not found";
        }

        tournamentRepo.delete(tournament);

        return "Tournament deleted successfully";
    }

    public Tournament getTournamentById(Integer id) {
        return tournamentRepo.findTournamentById(id);
    }
}
