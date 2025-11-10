package com.gbc.goal_service.service;

import com.gbc.goal_service.model.Goal;
import com.gbc.goal_service.repo.GoalRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.*;

@Service
public class GoalService {
  private final GoalRepository repo;
  private final WebClient client;

  public GoalService(GoalRepository repo, @Value("${resource.service.base}") String baseUrl){
    this.repo = repo;
    this.client = WebClient.builder().baseUrl(baseUrl).build();
  }

  public List<Goal> all(){ return repo.findAll(); }
  public List<Goal> byStatus(String status){ return repo.findByStatusIgnoreCase(status); }
  public List<Goal> byCategory(String cat){ return repo.findByCategoryIgnoreCase(cat); }
  public Goal create(Goal g){ return repo.save(g); }
  public Goal update(String id, Goal g){ g.setId(id); return repo.save(g); }
  public void delete(String id){ repo.deleteById(id); }

  public Object suggestedResourcesFor(String category){
    return client.get()
      .uri(uri -> uri.path("/resources").queryParam("category", category).build())
      .retrieve().bodyToMono(Object.class).block();
  }

  public Goal complete(String id){
    var g = repo.findById(id).orElseThrow();
    g.setStatus("completed");
    return repo.save(g);
  }
}
