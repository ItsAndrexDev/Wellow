package org.andrxserver.wellow.database;

import org.andrxserver.wellow.database.repos.UserRepository;
import org.andrxserver.wellow.database.schemas.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserManager {
    @Autowired
    private UserRepository userRepository;

    public void registerUser(User user) throws IllegalArgumentException{
        if(findUserByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }
        userRepository.save(user);
    }
    public void deleteUser(User user) {
        userRepository.delete(user);
    }
    public Optional<User> findUserById(int id) {
        return userRepository.findById(id);
    }
    public Optional<User> findUserByUsername(String username) {
        for(User user : userRepository.findAll()) {
            if(user.getUsername().equals(username)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

}
