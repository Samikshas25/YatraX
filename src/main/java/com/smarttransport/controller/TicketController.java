
package com.smarttransport.controller;

import com.smarttransport.model.Ticket;
import com.smarttransport.service.TicketService;
import com.smarttransport.service.PdfService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TicketController {

    private final TicketService ticketService;
    private final PdfService pdfService;

    public TicketController(
            TicketService ticketService,
            PdfService pdfService) {
        this.ticketService = ticketService;
        this.pdfService = pdfService;
    }

    // Display all generated tickets
    @GetMapping("/ticket-list")
    public String ticketList(Model model) {
        model.addAttribute(
                "tickets",
                ticketService.getAllTickets()
        );

        return "ticket-list";
    }

    // Display a single ticket
    @GetMapping("/ticket/view/{id}")
    public String viewTicket(
            @PathVariable Long id,
            Model model) {

        Ticket ticket = ticketService.getTicketById(id);
        model.addAttribute("ticket", ticket);

        return "ticket";
    }

    // Download ticket as PDF
    @GetMapping("/ticket/pdf/{id}")
    public ResponseEntity<byte[]> downloadTicketPdf(
            @PathVariable Long id) {

        Ticket ticket = ticketService.getTicketById(id);
        byte[] pdf = pdfService.generateTicketPdf(ticket);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=ticket-"
                                + ticket.getTicketNumber() + ".pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}