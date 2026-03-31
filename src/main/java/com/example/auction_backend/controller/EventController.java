package com.example.auction_backend.controller;

import com.example.auction_backend.model.Event;
import com.example.auction_backend.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/event")
public class EventController {
    @Autowired
    private EventService eventService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@RequestBody Event event){
        eventService.AddEvent(event);
        return ResponseEntity.ok("event added successfully!!");
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getEvent(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails){
        return ResponseEntity.ok(eventService.getEvent(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{eventId}/extend")
    public ResponseEntity<?> extendEvent(@PathVariable long eventId,@RequestParam int hours ){
              eventService.extendEvent(eventId,hours);
              return ResponseEntity.ok("event extended");
    }

}
