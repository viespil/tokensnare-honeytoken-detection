package com.honeyTokens.honeyTokens_server.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.honeyTokens.honeyTokens_server.model.User;

// repositorio de users
@Repository
public interface UserRepository extends JpaRepository<User,UUID> {
    
    User findByMail(String mail);

    boolean existsByMail(String mail);
}
