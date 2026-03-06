package com.backpackr.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.backpackr.backend.entities.User;
import com.backpackr.backend.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User createUser(User user){
        if (user.getRole() == null || user.getRole().isEmpty()){
            user.setRole("NORMAL_USER");
        }
        return userRepository.save(user);
    }
}
