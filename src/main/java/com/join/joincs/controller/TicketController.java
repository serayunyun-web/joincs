package com.join.joincs.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.join.joincs.dto.CreateMessageRequest;
import com.join.joincs.dto.CreateTicketRequest;
import com.join.joincs.dto.Ticket;
import com.join.joincs.dto.TicketMessage;
import com.join.joincs.service.MessageService;
import com.join.joincs.service.TicketService;

@RestController
public class TicketController {

    private final TicketService ticketService;
    private final MessageService messageService;

    public TicketController(TicketService ticketService, MessageService messageService) {
        this.ticketService = ticketService;
        this.messageService = messageService;
    }

    // tickets
    @GetMapping("/api/tickets")
    public List<Ticket> getTickets() {
        return ticketService.findAll();
    }

    @PostMapping("/api/tickets")
    public Ticket createTicket(@RequestBody CreateTicketRequest req) {
        return ticketService.create(req.getSubject());
    }

    // messages
    @GetMapping("/api/tickets/{ticketId}/messages")
    public List<TicketMessage> getMessages(@PathVariable Long ticketId) {
        return messageService.findByTicketId(ticketId);
    }

    @PostMapping("/api/tickets/{ticketId}/messages")
    public TicketMessage createMessage(@PathVariable Long ticketId,
                                       @RequestBody CreateMessageRequest req) {
        return messageService.create(ticketId, req.getSenderType(), req.getMessage());
    }
}