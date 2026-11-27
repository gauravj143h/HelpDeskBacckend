package com.example.helpdesk.controller;


import com.example.helpdesk.DTO.MessageRequestDTO;
import com.example.helpdesk.DTO.MessageResponseDTO;
import com.example.helpdesk.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/message")
public class MessageController {
    MessageService messageService;
    public MessageController(MessageService messageService){
        this.messageService = messageService;
    }

    @PostMapping("/messagepost")
    public ResponseEntity<MessageResponseDTO> SendMessage(
            @RequestParam long ticketId,
            @RequestParam long senderId,
            @RequestParam String message,
            @RequestParam(required = false) List<MultipartFile> files) throws IOException {
        return ResponseEntity.ok(messageService.sendmessage(message, ticketId, senderId,files));
    }

    @GetMapping("/getmessages")
    public ResponseEntity<List<MessageResponseDTO>> getMessages(@RequestParam long ticketId) {
        return ResponseEntity.ok(messageService.getMessages(ticketId));
    }
}
