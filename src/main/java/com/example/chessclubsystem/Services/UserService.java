
package com.example.chessclubsystem.Services;

import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public String addUser(User user) {

        if (user.getRole().equalsIgnoreCase("ADMIN")) {
            return "You cannot create ADMIN through registration";
        }

        if (userRepo.existsByEmail(user.getEmail())) {
            return "Email already exists";
        }

        user.setIsCoachActive(false);
        userRepo.save(user);
        return "User added successfully";
    }

    public String updateUser(Integer id, User updatedUser) {

        User old = userRepo.findUsersById(id);
        if (old == null) {
            return "User not found";
        }

        if (updatedUser.getRole().equalsIgnoreCase("ADMIN")) {
            return "Cannot change role to ADMIN";
        }

        if (!old.getEmail().equals(updatedUser.getEmail())) {
            if (userRepo.existsByEmail(updatedUser.getEmail())) {
                return "Email already exists";
            }
        }

        old.setName(updatedUser.getName());
        old.setEmail(updatedUser.getEmail());
        old.setPassword(updatedUser.getPassword());
        old.setRole(updatedUser.getRole());

        userRepo.save(old);
        return "User updated successfully";
    }

    public String deleteUser(Integer id) {

        User user = userRepo.findUsersById(id);

        if (user == null) {
            return "User not found";
        }

        userRepo.delete(user);
        return "User deleted successfully";
    }

        public String acceptCoach(Integer adminId,String coachEmail){
            User coach = userRepo.findUserByEmail(coachEmail);

            if(!(userRepo.findUsersById(adminId).getRole().equals("ADMIN"))){
                return "only admin can accept coach request ";
            }
            if(userRepo.findUserByEmail(coachEmail)==null){
                return "coach email not found";
            }
            if(!(userRepo.findUserByEmail(coachEmail).getRole().equals("COACH"))){
                return "email owner is not applying for coaching role";
            }
            coach.setIsCoachActive(true);
            userRepo.save(coach);
            return "coach is accepted";
        }

    public User getUserById(Integer id) {
        return userRepo.findUsersById(id);
    }

    public User getUserByEmail(String email) {
        return userRepo.findUserByEmail(email);
    }
}