package com.example.helpdesk.DTO;

import com.example.helpdesk.entity.TicketEntity;
import com.example.helpdesk.entity.UserEntity;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class MessageResponseDTO {
    private String message;
    private String sender;
    private Date timestamp;
}
