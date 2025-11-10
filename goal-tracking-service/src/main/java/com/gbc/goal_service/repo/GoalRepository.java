package com.gbc.goal_service.repo;

import com.gbc.goal_service.model.Goal;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface GoalRepository extends MongoRepository<Goal,String> {
  List<Goal> findByStatusIgnoreCase(String status);
  List<Goal> findByCategoryIgnoreCase(String category);
}
