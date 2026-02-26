package com.join.joincs.dto;

public class Ticket {

    private Long id;
    private String subject;
    private String status;

    public Ticket(Long id, String subject, String status) {
        this.id = id;
        this.subject = subject;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getSubject() {
        return subject;
    }

    public String getStatus() {
        return status;
    }
}