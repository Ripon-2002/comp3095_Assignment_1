package com.gbc.event_service;

import com.gbc.event_service.model.Event;
import com.gbc.event_service.repo.EventRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.HashSet;

@Testcontainers
@SpringBootTest
class EventRepositoryIT {
  static PostgreSQLContainer<?> pg = new PostgreSQLContainer<>("postgres:16");
  @DynamicPropertySource
  static void props(DynamicPropertyRegistry r){
    pg.start();
    r.add("spring.datasource.url", pg::getJdbcUrl);
    r.add("spring.datasource.username", pg::getUsername);
    r.add("spring.datasource.password", pg::getPassword);
    r.add("spring.jpa.hibernate.ddl-auto", () -> "update");
  }

  @Autowired EventRepository repo;

  @Test void saveAndQueryByDate(){
    var e = new Event(null,"Yoga","desc","2025-10-01","GBC-Atrium",50,"mindfulness", new HashSet<>());
    repo.save(e);
    assertFalse(repo.findByDate("2025-10-01").isEmpty());
  }
}
