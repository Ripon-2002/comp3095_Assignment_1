package com.gbc.goal_service.web;

import com.gbc.goal_service.model.Goal;
import com.gbc.goal_service.service.GoalService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/goals")
public class GoalController {
  private final GoalService svc;
  public GoalController(GoalService svc){ this.svc = svc; }

  @GetMapping
  public List<Goal> list(@RequestParam(required=false) String status,
                         @RequestParam(required=false) String category){
    if(status!=null) return svc.byStatus(status);
    if(category!=null) return svc.byCategory(category);
    return svc.all();
  }
  @PostMapping public Goal create(@RequestBody Goal g){ return svc.create(g); }
  @PutMapping("/{id}") public Goal update(@PathVariable String id, @RequestBody Goal g){ return svc.update(id,g); }
  @DeleteMapping("/{id}") public void delete(@PathVariable String id){ svc.delete(id); }

  @PatchMapping("/{id}/complete") public Goal complete(@PathVariable String id){ return svc.complete(id); }

  @GetMapping("/suggest/{category}")
  public Object suggest(@PathVariable String category){ return svc.suggestedResourcesFor(category); }
}
