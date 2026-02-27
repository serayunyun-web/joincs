package com.join.joincs.dto;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;

public class TicketMessage {

    private Long id;
    private Long ticketId;
    private String senderType; // "USER" 或 "ADMIN"/"STAFF"
    private String message;

    // 設定 JSON 回傳時間格式
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    // 建立時自動帶入現在時間
    public TicketMessage(Long id, Long ticketId, String senderType, String message) {
        this.id = id;
        this.ticketId = ticketId;
        this.senderType = senderType;
        this.message = message;
        this.createdAt = LocalDateTime.now();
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}