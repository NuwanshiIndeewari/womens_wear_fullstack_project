package com.sheStyle.backend.service;

import com.sheStyle.backend.model.User;
import com.sheStyle.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public String register(User user) {
        repo.save(user);
        return "User registered!";
    }

    public String login(String email, String password) {
        Optional<User> user = repo.findByEmail(email);

        if(user.isPresent() && user.get().getPassword().equals(password))
            return "Login success";
        else
            return "Invalid credentials";
    }
}
