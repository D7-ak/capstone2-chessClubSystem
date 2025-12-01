package com.example.chessclubsystem.Services;

import com.example.chessclubsystem.Models.TrainingRegistration;
import com.example.chessclubsystem.Models.TrainingSession;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.TrainingRegistrationRepo;
import com.example.chessclubsystem.Repo.TrainingSessionRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainingRegistrationService {

    private final TrainingRegistrationRepo regRepo;
    private final TrainingSessionRepo sessionRepo;
    private final UserRepo userRepo;

    public List<TrainingRegistration> getAllRegistrations() {
        return regRepo.findAll();
    }

    public String addRegistration(TrainingRegistration reg) {

        User user = userRepo.findUsersById(reg.getUserId());
        if (user == null) {
            return "User not found";
        }

        TrainingSession session = sessionRepo.findTrainingSessionById(reg.getSessionId());
        if (session == null) {
            return "Training session not found";
        }

        // Check if user already registered
        List<TrainingRegistration> registrations =
                regRepo.findTrainingRegistrationBySessionId(reg.getSessionId());

        for (TrainingRegistration r : registrations) {
            if (r.getUserId().equals(reg.getUserId())) {
                return "User already registered in this training session";
            }
        }

        // Check capacity
        if (registrations.size() >= session.getCapacity()) {
            return "Training session is full";
        }

        reg.setRegisteredAt(LocalDate.now());
        regRepo.save(reg);

        return "User registered to training session successfully";
    }

    public String deleteRegistration(Integer id) {

        TrainingRegistration reg = regRepo.findTrainingRegistrationById(id);

        if (reg == null) {
            return "Registration not found";
        }

        regRepo.delete(reg);
        return "Registration deleted successfully";
    }

    public TrainingRegistration getRegistrationById(Integer id) {
        return regRepo.findTrainingRegistrationById(id);
    }

    public List<TrainingRegistration> getRegistrationsBySession(Integer sessionId) {
        return regRepo.findTrainingRegistrationBySessionId(sessionId);
    }

    public List<TrainingRegistration> getRegistrationsByUser(Integer userId) {
        return regRepo.findTrainingRegistrationByUserId(userId);
    }
}
