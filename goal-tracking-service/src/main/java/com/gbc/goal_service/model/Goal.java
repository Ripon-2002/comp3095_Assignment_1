package com.gbc.goal_service.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("goals")
public class Goal {
  @Id
  private String id;
  private String title;
  private String description;
  private String targetDate;
  private String status;
  private String category;

  public Goal(){}

  public String getId(){ return id; }
  public void setId(String id){ this.id = id; }
  public String getTitle(){ return title; }
  public void setTitle(String title){ this.title = title; }
  public String getDescription(){ return description; }
  public void setDescription(String description){ this.description = description; }
  public String getTargetDate(){ return targetDate; }
  public void setTargetDate(String targetDate){ this.targetDate = targetDate; }
  public String getStatus(){ return status; }
  public void setStatus(String status){ this.status = status; }
  public String getCategory(){ return category; }
  public void setCategory(String category){ this.category = category; }
}
