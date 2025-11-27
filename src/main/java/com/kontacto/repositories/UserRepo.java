package com.kontacto.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kontacto.entities.User;
import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User, String>{
    //extra method db relatedoperations
    //custom query methods
    //custon finder methods

    Optional<User> findByEmail(String email);

    Optional<User> findByEmailAndPassword(String email, String password);

}
