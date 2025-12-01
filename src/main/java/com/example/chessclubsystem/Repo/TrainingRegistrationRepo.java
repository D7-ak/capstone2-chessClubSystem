package com.example.chessclubsystem.Repo;

import com.example.chessclubsystem.Models.TrainingRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainingRegistrationRepo extends JpaRepository<TrainingRegistration, Integer> {

    TrainingRegistration findTrainingRegistrationById(Integer id);

    List<TrainingRegistration> findTrainingRegistrationBySessionId(Integer sessionId);

    List<TrainingRegistration> findTrainingRegistrationByUserId(Integer userId);

    List<TrainingRegistration> findTrainingRegistrationsByUserIdAndSessionId(Integer userId, Integer sessionId);
}
