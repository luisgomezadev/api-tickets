package com.lgdev.tickets.model.exception;

public class TicketByIdNotFound extends RuntimeException {
    public TicketByIdNotFound(Long id) {
        super("Ticket with ID " + id + " not found");
    }
}
