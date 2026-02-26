package com.join.joincs.dto;

public class CreateMessageRequest {

    private String senderType; // "USER" 或 "STAFF"
    private String message;

    public String getSenderType() {
        return senderType;
    }

    public void setSenderType(String senderType) {
        this.senderType = senderType;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}