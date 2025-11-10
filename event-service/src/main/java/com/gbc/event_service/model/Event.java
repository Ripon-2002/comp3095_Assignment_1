package com.gbc.event_service.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name="events")
public class Event {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String title;
  @Column(length=2000)
  private String description;
  private String date;
  private String location;
  private Integer capacity;
  private String category;

  @ElementCollection(fetch=FetchType.EAGER)
  private Set<String> registeredStudents = new HashSet<>();

  public Event(){}

  public Event(Long id, String title, String description, String date, String location,
               Integer capacity, String category, Set<String> registeredStudents){
    this.id=id; this.title=title; this.description=description; this.date=date;
    this.location=location; this.capacity=capacity; this.category=category;
    this.registeredStudents = registeredStudents==null? new HashSet<>() : registeredStudents;
  }

  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public String getTitle(){ return title; }
  public void setTitle(String title){ this.title = title; }
  public String getDescription(){ return description; }
  public void setDescription(String description){ this.description = description; }
  public String getDate(){ return date; }
  public void setDate(String date){ this.date = date; }
  public String getLocation(){ return location; }
  public void setLocation(String location){ this.location = location; }
  public Integer getCapacity(){ return capacity; }
  public void setCapacity(Integer capacity){ this.capacity = capacity; }
  public String getCategory(){ return category; }
  public void setCategory(String category){ this.category = category; }
  public Set<String> getRegisteredStudents(){ return registeredStudents; }
  public void setRegisteredStudents(Set<String> s){ this.registeredStudents = s; }
}
