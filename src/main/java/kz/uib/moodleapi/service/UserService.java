package kz.uib.moodleapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.uib.moodleapi.entity.User;
import kz.uib.moodleapi.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public int addUser(User user) {
        return userRepository.save(user);
    }

    public int updateUser(User user) {
        return userRepository.save(user);
    }

    public int deleteUser(Long id) {
        return userRepository.deleteById(id);
    }
}
