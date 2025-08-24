package com.lgdev.tickets.service.impl;

import com.lgdev.tickets.dto.PageResponse;
import com.lgdev.tickets.dto.TicketRequest;
import com.lgdev.tickets.dto.TicketResponse;
import com.lgdev.tickets.model.Ticket;
import com.lgdev.tickets.model.exception.TicketByIdNotFound;
import com.lgdev.tickets.repository.TicketRepository;
import com.lgdev.tickets.service.TicketService;
import com.lgdev.tickets.util.TicketMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final TicketMapper mapper;

    @Override
    public PageResponse<TicketResponse> getAll(String user, Pageable pageable) {
        Page<Ticket> tickets;
        if (user != null) {
            tickets = ticketRepository.findByUser(user, pageable);
        } else {
            tickets = ticketRepository.findAll(pageable);
        }

        Page<TicketResponse> dtoPage = tickets.map(mapper::toDTO);
        return new PageResponse<>(
                dtoPage.getContent(),
                dtoPage.getNumber(),
                dtoPage.getSize(),
                dtoPage.getTotalElements(),
                dtoPage.getTotalPages(),
                dtoPage.isLast()
        );
    }

    @Override
    public Optional<TicketResponse> getById(Long id) {
        return ticketRepository.findById(id)
                .map(mapper::toDTO);
    }

    @Override
    public TicketResponse create(TicketRequest request) {
        Ticket ticket = mapper.toEntity(request);
        return mapper.toDTO(ticketRepository.save(ticket));
    }

    @Override
    public TicketResponse update(Long id, TicketRequest request) {
        return ticketRepository.findById(id).map(t -> {
            t.setUser(request.getUser());
            t.setStatus(request.getStatus());
            return mapper.toDTO(ticketRepository.save(t));
        }).orElseThrow(() -> new TicketByIdNotFound(id));
    }

    @Override
    public void delete(Long id) {
        ticketRepository.deleteById(id);
    }
}
