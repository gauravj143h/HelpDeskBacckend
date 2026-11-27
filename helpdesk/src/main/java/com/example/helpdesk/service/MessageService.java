package com.example.helpdesk.service;

import com.example.helpdesk.DTO.MessageRequestDTO;
import com.example.helpdesk.DTO.MessageResponseDTO;
import com.example.helpdesk.entity.AttachmentEntity;
import com.example.helpdesk.entity.MessageEntity;
import com.example.helpdesk.entity.TicketEntity;
import com.example.helpdesk.entity.UserEntity;
import com.example.helpdesk.exceptions.ResourseNotfoundException;
import com.example.helpdesk.repository.AttachmentRepo;
import com.example.helpdesk.repository.MessageRepo;
import com.example.helpdesk.repository.TicketRepo;
import com.example.helpdesk.repository.UserRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class MessageService {
    MessageRepo messageRepo;
    TicketRepo ticketRepo;
    UserRepo userRepo;
    AttachmentRepo attachmentRepo;
    public MessageService(MessageRepo messageRepo,TicketRepo ticketRepo,UserRepo userRepo,AttachmentRepo attachmentRepo){
        this.messageRepo = messageRepo;
        this.ticketRepo = ticketRepo;
        this.userRepo = userRepo;
        this.attachmentRepo = attachmentRepo;
    }
    public MessageResponseDTO sendmessage(String messageText, long ticketId, long senderId, List<MultipartFile> files) throws IOException {
        // Step 1: Find the ticket
        TicketEntity ticket = ticketRepo.findById(ticketId)
                .orElseThrow(() -> new ResourseNotfoundException("Ticket not found"));

        // Step 2: Find the sender
        UserEntity sender = userRepo.findById(senderId)
                .orElseThrow(() -> new ResourseNotfoundException("User not found"));
        MessageEntity response =  DtoToEntity(messageText);
        response.setTicket(ticket);
        response.setSender(sender);
       MessageEntity mentity =  messageRepo.save(response);
        // Step 3: Save files (if any)
        if (files != null && !files.isEmpty()) {
            for (MultipartFile file : files) {

                // 3a: Save file to disk
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                String filePath = System.getProperty("user.dir") + "/uploads/" + fileName;
                file.transferTo(new File(filePath));

                // 3b: Save file info to database
                AttachmentEntity attachment = new AttachmentEntity();
                attachment.setFileName(file.getOriginalFilename());
                attachment.setFilePath(filePath);
                attachment.setFileType(file.getContentType());
                attachment.setMessage(mentity);

                attachmentRepo.save(attachment);
            }
        }

        MessageResponseDTO ResponseDTO = EntityToDto(mentity);
        return ResponseDTO;
    }

    public List<MessageResponseDTO> getMessages(long ticketId){
        List<MessageEntity> messages = messageRepo.findByTicketId(ticketId);
        List<MessageResponseDTO> dtos = new ArrayList<>();
        for (MessageEntity msg : messages) {
            dtos.add(EntityToDto(msg));
        }
        return dtos;
    }

    private MessageEntity DtoToEntity(String message){
        MessageEntity msg = new MessageEntity();
        msg.setMessage(message);
        msg.setTimestamp(new Date());
        return msg;
    }

    private MessageResponseDTO EntityToDto(MessageEntity entity){
        MessageResponseDTO msg = new MessageResponseDTO();
        msg.setTimestamp(entity.getTimestamp());
        msg.setSender(entity.getSender().getName());
        msg.setMessage(entity.getMessage());

        return msg;
    }






}
