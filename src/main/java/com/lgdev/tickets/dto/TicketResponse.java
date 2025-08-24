package com.lgdev.tickets.dto;

import com.lgdev.tickets.model.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketResponse {
    private Long id;
    private String user;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private Status status;
}
