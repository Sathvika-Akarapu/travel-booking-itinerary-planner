package com.example.demo.Service;

import com.example.demo.Entity.User;
import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Long id);
    void registerUser(User user);
    void updateUser(Long id, User user);
    void deleteUser(Long id);
    User findByEmail(String email);
    boolean validateUser(String email, String password); 
    // For manual validation
}
