package com.gbc.event_service.web;

import com.gbc.event_service.model.Event;
import com.gbc.event_service.service.EventService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/events")
public class EventController {
  private final EventService svc;
  public EventController(EventService svc){ this.svc = svc; }

  @GetMapping
  public List<Event> list(@RequestParam(required=false) String date,
                          @RequestParam(required=false) String location){
    if(date!=null) return svc.byDate(date);
    if(location!=null) return svc.byLocation(location);
    return svc.all();
  }

  @PostMapping public Event create(@RequestBody Event e){ return svc.create(e); }
  @PutMapping("/{id}") public Event update(@PathVariable Long id, @RequestBody Event e){ return svc.update(id,e); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ svc.delete(id); }

  @PostMapping("/{id}/register")
  public Event register(@PathVariable Long id, @RequestParam String email){ return svc.register(id,email); }

  @GetMapping("/{id}/resources")
  public Object resourcesForEvent(@PathVariable Long id){
    Event e = svc.all().stream().filter(ev -> ev.getId().equals(id)).findFirst().orElseThrow();
    return svc.linkedResources(e.getCategory());
  }
}
