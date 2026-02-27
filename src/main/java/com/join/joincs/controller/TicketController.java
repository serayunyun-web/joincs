package com.join.joincs.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.join.joincs.dto.CreateMessageRequest;
import com.join.joincs.dto.CreateTicketRequest;
import com.join.joincs.dto.Ticket;
import com.join.joincs.dto.TicketMessage;
import com.join.joincs.service.MessageService;
import com.join.joincs.service.TicketService;

@RestController
@RequestMapping("/api/tickets")  // ⭐ 統一前綴
public class TicketController {

    private final TicketService ticketService;
    private final MessageService messageService;

    public TicketController(TicketService ticketService,
                            MessageService messageService) {
        this.ticketService = ticketService;
        this.messageService = messageService;
    }

    // ===============================
    // 工單 API
    // ===============================

    // 取得所有工單
    @GetMapping
    public List<Ticket> getTickets() {
        return ticketService.findAll();
    }

    // 建立工單
    @PostMapping
    public Ticket createTicket(@RequestBody CreateTicketRequest req) {
        return ticketService.create(req.getSubject());
    }

    // ===============================
    // 訊息 API
    // ===============================

    // 取得某工單所有訊息
    @GetMapping("/{ticketId}/messages")
    public List<TicketMessage> getMessages(@PathVariable Long ticketId) {
        return messageService.findByTicketId(ticketId);
    }

    // 在某工單底下新增訊息
    @PostMapping("/{ticketId}/messages")
    public TicketMessage createMessage(
            @PathVariable Long ticketId,
            @RequestBody CreateMessageRequest req) {

        return messageService.create(
                ticketId,
                req.getSenderType(),
                req.getMessage()
        );
    }
}