package com.generation.intercom.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.intercom.entities.IntercomMessage;

public interface MessageRepo extends JpaRepository<IntercomMessage,Long>
{
}
