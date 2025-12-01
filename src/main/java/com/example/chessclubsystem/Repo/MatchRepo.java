package com.example.chessclubsystem.Repo;

import com.example.chessclubsystem.Models.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MatchRepo extends JpaRepository<Match, Integer> {
    Match findMatchById(Integer id);

    List<Match> findMatchByWhitePlayerId(Integer userId);

    List<Match> findMatchByBlackPlayerId(Integer userId);

    @Query("""
       SELECT m.moves
       FROM Match m
       WHERE m.whitePlayerId = :userId OR m.blackPlayerId = :userId
       ORDER BY m.playedAt DESC
       """)
    List<String> findAllMovesByUser(@Param("userId") Integer userId);
}
