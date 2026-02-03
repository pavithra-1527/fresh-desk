package com.example.freshdeskproject.service;

import java.util.List;

import com.example.freshdeskproject.model.Ticket;

public interface TicketService {

    Ticket createTicket(Ticket ticket);

    List<Ticket> getAllTickets();

    Ticket getTicketById(Long id);

    Ticket updateTicket(Long id, Ticket ticket);

    void deleteTicket(Long id);
}
