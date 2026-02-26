package com.join.joincs.dto;

public class TicketMessage {

    private Long id;
    private Long ticketId;
    private String senderType; // "USER" 或 "STAFF"
    private String message;

    public TicketMessage(Long id, Long ticketId, String senderType, String message) {
        this.id = id;
        this.ticketId = ticketId;
        this.senderType = senderType;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public Long getTicketId() {
        return ticketId;
    }

    public String getSenderType() {
        return senderType;
    }

    public String getMessage() {
        return message;
    }
}