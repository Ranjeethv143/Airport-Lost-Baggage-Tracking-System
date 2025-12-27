package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Ticket;
import com.examly.springapp.service.TicketService;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    @Autowired
    private TicketService ticketService;
    @PostMapping
    public ResponseEntity<Ticket> addTicket(@RequestBody Ticket ticket){
        Ticket newTicket=ticketService.addTicket(ticket);
        return ResponseEntity.status(HttpStatus.CREATED).body(newTicket);
    }
    @GetMapping()
    public List<Ticket> getAllTickets(){
       return ticketService.getAllTickets();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable long id){
        Ticket nTicket=ticketService.getTicketById(id);
        return ResponseEntity.ok(nTicket);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicket(@PathVariable long id,@RequestBody Ticket ticket){
        Ticket updatedTicket=ticketService.updateTicket(id, ticket);
        return ResponseEntity.ok(updatedTicket);
    }
}
