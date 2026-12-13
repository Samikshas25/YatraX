package com.smarttransport.service;

import com.smarttransport.model.Ticket;
import com.smarttransport.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Ticket not found."));
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
}