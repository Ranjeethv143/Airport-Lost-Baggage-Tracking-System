package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Ticket;
import com.examly.springapp.repository.TicketRepo;

@Service
public class TicketService {
    @Autowired
    private TicketRepo ticketRepo;
    public Ticket addTicket(Ticket ticket){
        return ticketRepo.save(ticket);
    }
    public List<Ticket> getAllTickets(){
        return ticketRepo.findAll();
    }
    public Ticket getTicketById(long id){
        return ticketRepo.findById(id).orElseThrow();
    }
    public Ticket updateTicket(long id,Ticket updatedTicket){
       Ticket existingTicket=ticketRepo.findById(id).orElseThrow();
       existingTicket.setTitle(updatedTicket.getTitle());
       existingTicket.setDescription(updatedTicket.getDescription());
       existingTicket.setStatus(updatedTicket.getStatus());
       existingTicket.setPriority(updatedTicket.getPriority());
       return ticketRepo.save(existingTicket); 
    }
}
