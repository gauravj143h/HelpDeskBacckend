package com.example.helpdesk.repository;

import com.example.helpdesk.entity.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepo extends JpaRepository<MessageEntity,Long> {
    List<MessageEntity> findByTicketId(Long ticketId);
}
