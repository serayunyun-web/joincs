package com.join.joincs.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.join.joincs.dto.TicketMessage;

@Service
public class MessageService {

    private final List<TicketMessage> messages = new ArrayList<>();
    private long nextId = 1;

    public List<TicketMessage> findByTicketId(Long ticketId) {
        return messages.stream()
                .filter(m -> m.getTicketId().equals(ticketId))
                .collect(Collectors.toList());
    }

    public TicketMessage create(Long ticketId, String senderType, String message) {
        TicketMessage ticketMessage = new TicketMessage(nextId++, ticketId, senderType, message);
        messages.add(ticketMessage);
        return ticketMessage;
    }
}