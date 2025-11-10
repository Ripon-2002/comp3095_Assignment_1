package com.gbc.wellness_resource.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name="resources")
public class ResourceItem implements Serializable {
  private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String title;

  @Column(length=2000)
  private String description;

  private String category;
  private String url;

  public ResourceItem() {}
  public ResourceItem(Long id, String title, String description, String category, String url) {
    this.id = id; this.title = title; this.description = description; this.category = category; this.url = url;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public String getCategory() { return category; }
  public void setCategory(String category) { this.category = category; }
  public String getUrl() { return url; }
  public void setUrl(String url) { this.url = url; }
}
