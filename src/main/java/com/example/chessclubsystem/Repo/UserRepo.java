package com.example.chessclubsystem.Repo;

import com.example.chessclubsystem.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
    User findUsersById(Integer id);
    User findUserByEmail(String email);
    boolean existsByEmail(String email);
}

