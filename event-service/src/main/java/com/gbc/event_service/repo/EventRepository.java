package com.gbc.event_service.repo;

import com.gbc.event_service.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
  List<Event> findByDate(String date);
  List<Event> findByLocationIgnoreCase(String location);
}
