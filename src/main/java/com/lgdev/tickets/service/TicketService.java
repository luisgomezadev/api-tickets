package com.lgdev.tickets.service;

import com.lgdev.tickets.dto.PageResponse;
import com.lgdev.tickets.dto.TicketRequest;
import com.lgdev.tickets.dto.TicketResponse;
import com.lgdev.tickets.model.Ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface TicketService {
    PageResponse<TicketResponse> getAll(String user, Pageable pageable);
    Optional<TicketResponse> getById(Long id);
    TicketResponse create(TicketRequest ticket);
    TicketResponse update(Long id, TicketRequest ticket);
    void delete(Long id);
}
