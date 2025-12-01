package com.example.chessclubsystem.Services;

import com.example.chessclubsystem.Models.TrainingSession;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.TrainingSessionRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainingSessionService {

    private final TrainingSessionRepo sessionRepo;
    private final UserRepo userRepo;

    public List<TrainingSession> getAllSessions() {
        return sessionRepo.findAll();
    }

    public String addSession(TrainingSession session) {
        User coach = userRepo.findUsersById(session.getCoachId());
        if (coach == null) {
            return "Coach not found";
        }
        if (!coach.getRole().equalsIgnoreCase("COACH")) {
            return "User is not a COACH";
        }
        if(!coach.getIsCoachActive()){
            return "coach account not accepted yet";
        }
        sessionRepo.save(session);
        return "Training session added successfully";
    }

    public String updateSession(Integer id, TrainingSession newSession) {

        TrainingSession old = sessionRepo.findTrainingSessionById(id);
        if (old == null) {
            return "Training session not found";
        }

        User coach = userRepo.findUsersById(newSession.getCoachId());
        if (coach == null) {
            return "Coach not found";
        }

        if (!coach.getRole().equalsIgnoreCase("COACH")) {
            return "User is not a COACH";
        }
        if(!coach.getIsCoachActive()){
            return "coach account not accepted yet";
        }

        old.setCoachId(newSession.getCoachId());
        old.setTopic(newSession.getTopic());
        old.setDescription(newSession.getDescription());
        old.setLevel(newSession.getLevel());
        old.setDate(newSession.getDate());
        old.setCapacity(newSession.getCapacity());

        sessionRepo.save(old);

        return "Training session updated successfully";
    }

    public String deleteSession(Integer id) {

        TrainingSession session = sessionRepo.findTrainingSessionById(id);
        if (session == null) {
            return "Training session not found";
        }

        sessionRepo.delete(session);
        return "Training session deleted successfully";
    }

    public TrainingSession getSessionById(Integer id) {
        return sessionRepo.findTrainingSessionById(id);
    }

    public List<TrainingSession> getSessionsByCoach(Integer coachId) {
        return sessionRepo.findTrainingSessionByCoachId(coachId);
    }
}
