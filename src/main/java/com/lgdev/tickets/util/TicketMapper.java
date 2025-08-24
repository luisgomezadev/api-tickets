package com.lgdev.tickets.util;

import com.lgdev.tickets.dto.TicketRequest;
import com.lgdev.tickets.dto.TicketResponse;
import com.lgdev.tickets.model.Ticket;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {

    public Ticket toEntity(TicketRequest request) {
        return Ticket.builder()
                .user(request.getUser())
                .status(request.getStatus())
                .build();
    }

    public TicketResponse toDTO(Ticket ticket) {
        return TicketResponse.builder()
                .id(ticket.getId())
                .user(ticket.getUser())
                .createdDate(ticket.getCreatedDate())
                .updatedDate(ticket.getUpdatedDate())
                .status(ticket.getStatus())
                .build();
    }

}
