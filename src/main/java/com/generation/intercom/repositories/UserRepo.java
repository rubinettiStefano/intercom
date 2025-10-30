package com.generation.intercom.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.intercom.entities.User;

public interface UserRepo extends JpaRepository<User,Long>
{
    User findByUsername(String username);
}
