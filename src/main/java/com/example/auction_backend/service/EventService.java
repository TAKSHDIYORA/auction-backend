package com.example.auction_backend.service;

import com.example.auction_backend.model.Event;
import com.example.auction_backend.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    @Autowired
    private EventRepository eventRepository;
    @Transactional
    public void AddEvent(Event event){
         eventRepository.save(event);
    }
    public Event getEvent(Long id){
         Optional<Event> event = eventRepository.findById(id);

         return event.get();
    }

    @Transactional
    public void extendEvent(Long eventId,int hours){
         Event event = eventRepository.findById(eventId).get();

        LocalDateTime currEndTime = event.getEndTime();
        LocalDateTime newEndTime = currEndTime.plusHours(hours);

        event.setEndTime(newEndTime);

        eventRepository.save(event);

    }

}
