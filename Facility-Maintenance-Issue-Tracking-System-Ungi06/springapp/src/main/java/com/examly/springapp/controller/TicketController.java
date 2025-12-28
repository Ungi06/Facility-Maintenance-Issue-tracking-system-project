package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @GetMapping("/{id}")
        public String getUserById(@PathVariable Long id) {
                return "Ticket";
                    }
                    }
                    