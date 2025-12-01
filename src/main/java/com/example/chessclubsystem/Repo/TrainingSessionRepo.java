package com.example.chessclubsystem.Repo;

import com.example.chessclubsystem.Models.TrainingSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainingSessionRepo extends JpaRepository<TrainingSession, Integer> {

    TrainingSession findTrainingSessionById(Integer id);

    List<TrainingSession> findTrainingSessionByCoachId(Integer coachId);
}

