package com.gbc.wellness_resource;

import com.gbc.wellness_resource.model.ResourceItem;
import com.gbc.wellness_resource.repo.ResourceRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

@Testcontainers
@SpringBootTest
class ResourceRepositoryIT {
  static PostgreSQLContainer<?> pg = new PostgreSQLContainer<>("postgres:16");

  @DynamicPropertySource
  static void props(DynamicPropertyRegistry r){
    pg.start();
    r.add("spring.datasource.url", pg::getJdbcUrl);
    r.add("spring.datasource.username", pg::getUsername);
    r.add("spring.datasource.password", pg::getPassword);
    r.add("spring.jpa.hibernate.ddl-auto", () -> "update");
  }

  @Autowired ResourceRepository repo;

  @Test void saveAndFindByCategory(){
    repo.save(new ResourceItem(null,"Mindful Breathing","desc","mindfulness","https://x"));
    List<ResourceItem> m = repo.findByCategoryIgnoreCase("mindfulness");
    Assertions.assertFalse(m.isEmpty());
  }
}
