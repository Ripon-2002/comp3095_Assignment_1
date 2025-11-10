package com.gbc.wellness_resource.repo;

import com.gbc.wellness_resource.model.ResourceItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResourceRepository extends JpaRepository<ResourceItem, Long> {
  List<ResourceItem> findByCategoryIgnoreCase(String category);
  List<ResourceItem> findByTitleContainingIgnoreCase(String q);
}
