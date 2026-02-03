package com.example.freshdeskproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.freshdeskproject.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
