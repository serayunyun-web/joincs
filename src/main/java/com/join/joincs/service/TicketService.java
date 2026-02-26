package com.join.joincs.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.join.joincs.dto.Ticket;

@Service
public class TicketService {

    // 用記憶體暫存（之後換成資料庫時，這裡會被 Repository 取代）
    private final List<Ticket> tickets = new ArrayList<>();
    private long nextId = 1;

    public TicketService() {
        // 先塞兩筆初始假資料
        tickets.add(new Ticket(nextId++, "我想詢問訂單狀態", "OPEN"));
        tickets.add(new Ticket(nextId++, "店家少給一杯", "OPEN"));
    }

    public List<Ticket> findAll() {
        // 回傳一份複本，避免外部修改到內部資料
        return Collections.unmodifiableList(tickets);
    }

    public Ticket create(String subject) {
        Ticket ticket = new Ticket(nextId++, subject, "OPEN");
        tickets.add(ticket);
        return ticket;
    }
}