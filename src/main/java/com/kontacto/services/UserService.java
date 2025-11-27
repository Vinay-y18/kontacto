package com.kontacto.services;

import java.util.List;
import java.util.Optional;

import com.kontacto.entities.User;

public interface UserService {
    User saveUser(User user);
    Optional<User> getUserById(String id);
    Optional<User> updateUser(User user);
    void deleteUser(String Id);
    boolean isUserExist(String usrId);
    boolean isUserExistByEmail(String email);
    List<User>getAllUsers();
}
