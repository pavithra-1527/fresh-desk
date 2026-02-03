package com.example.freshdeskproject.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.freshdeskproject.exception.TicketNotFoundException;
import com.example.freshdeskproject.model.Ticket;
import com.example.freshdeskproject.repository.TicketRepository;


@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id).orElseThrow(() -> new TicketNotFoundException("Ticket not found with id: " + id));
    }


    @Override
    public Ticket updateTicket(Long id, Ticket ticket) {
        Ticket existing = ticketRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        existing.setSubject(ticket.getSubject());
        existing.setStatus(ticket.getStatus());
        existing.setPriority(ticket.getPriority());

        return ticketRepository.save(existing);
    }

    @Override
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}
