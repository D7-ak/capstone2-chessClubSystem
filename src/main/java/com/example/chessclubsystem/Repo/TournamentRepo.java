package com.example.chessclubsystem.Repo;
import com.example.chessclubsystem.Models.Tournament;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TournamentRepo extends JpaRepository<Tournament, Integer> {

    Tournament findTournamentById(Integer id);
}
