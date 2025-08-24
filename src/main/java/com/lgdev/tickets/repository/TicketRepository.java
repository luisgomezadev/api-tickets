package com.lgdev.tickets.repository;

import com.lgdev.tickets.model.Ticket;
import com.lgdev.tickets.model.enums.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Page<Ticket> findByUser(String user, Pageable pageable);
}
