package com.gbc.wellness_resource.service;

import com.gbc.wellness_resource.model.ResourceItem;
import com.gbc.wellness_resource.repo.ResourceRepository;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ResourceService {
  private final ResourceRepository repo;
  public ResourceService(ResourceRepository repo){ this.repo = repo; }

  @Cacheable("resources_all")
  public List<ResourceItem> listAll(){ return repo.findAll(); }

  @Cacheable(value="resources_by_category", key="#category.toLowerCase()")
  public List<ResourceItem> byCategory(String category){ return repo.findByCategoryIgnoreCase(category); }

  @CacheEvict(value={"resources_all","resources_by_category"}, allEntries=true)
  public ResourceItem create(ResourceItem r){ return repo.save(r); }

  @CachePut(value="resource_one", key="#id")
  @CacheEvict(value={"resources_all","resources_by_category"}, allEntries=true)
  public ResourceItem update(Long id, ResourceItem r){
    r.setId(id); return repo.save(r);
  }

  @CacheEvict(value={"resources_all","resources_by_category","resource_one"}, allEntries=true)
  public void delete(Long id){ repo.deleteById(id); }
}
