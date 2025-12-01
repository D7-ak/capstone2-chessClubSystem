package com.example.chessclubsystem.Repo;

import com.example.chessclubsystem.Models.PlayerRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRatingRepo extends JpaRepository<PlayerRating, Integer> {

    PlayerRating findPlayerRatingById(Integer id);
    PlayerRating findPlayerRatingByUserId(Integer userId);

    @Query("SELECT p FROM PlayerRating p ORDER BY p.Rating DESC")
    List<PlayerRating> findAllByOrderByRatingDesc();

}