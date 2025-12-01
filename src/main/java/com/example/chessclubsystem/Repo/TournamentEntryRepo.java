package com.example.chessclubsystem.Repo;


import com.example.chessclubsystem.Models.TournamentEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TournamentEntryRepo extends JpaRepository<TournamentEntry, Integer> {

    TournamentEntry findTournamentEntryById(Integer id);

    List<TournamentEntry> findTournamentEntryByTournamentId(Integer tournamentId);

    List<TournamentEntry> findTournamentEntryByUserId(Integer userId);
}
