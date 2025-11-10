package com.gbc.event_service.service;

import com.gbc.event_service.model.Event;
import com.gbc.event_service.repo.EventRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.*;

@Service
public class EventService {
  private final EventRepository repo;
  private final WebClient client;

  public EventService(EventRepository repo, @Value("${resource.service.base}") String base){
    this.repo = repo;
    this.client = WebClient.builder().baseUrl(base).build();
  }

  public List<Event> all(){ return repo.findAll(); }
  public List<Event> byDate(String date){ return repo.findByDate(date); }
  public List<Event> byLocation(String loc){ return repo.findByLocationIgnoreCase(loc); }
  public Event create(Event e){ return repo.save(e); }
  public Event update(Long id, Event e){ e.setId(id); return repo.save(e); }
  public void delete(Long id){ repo.deleteById(id); }

  public Event register(Long id, String studentEmail){
    var e = repo.findById(id).orElseThrow();
    if(e.getCapacity()!=null && e.getRegisteredStudents().size() >= e.getCapacity()){
      throw new IllegalStateException("Event full");
    }
    e.getRegisteredStudents().add(studentEmail);
    return repo.save(e);
  }

  public Object linkedResources(String category){
    return client.get().uri(uri -> uri.path("/resources").queryParam("category", category).build())
      .retrieve().bodyToMono(Object.class).block();
  }
}
