package org.semennikov.service;

import org.semennikov.domain.Product;
import org.semennikov.domain.User;
import org.semennikov.exception.NotFoundException;
import org.semennikov.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User createUser(String username) {
        User user = new User(username);
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String.format("User with id: %d not found", id)));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<Product> getAllProductsByUserId(Long id) {
        return getUserById(id)
                .getProducts();
    }

    @Transactional
    public User updateUser(Long id, String newUsername) {
        User user = getUserById(id);

        user.setUsername(newUsername);
        return userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
