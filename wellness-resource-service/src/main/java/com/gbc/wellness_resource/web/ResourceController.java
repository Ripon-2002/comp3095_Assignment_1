package com.gbc.wellness_resource.web;

import com.gbc.wellness_resource.model.ResourceItem;
import com.gbc.wellness_resource.service.ResourceService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/resources")
public class ResourceController {
  private final ResourceService svc;
  public ResourceController(ResourceService svc){ this.svc = svc; }

  @GetMapping
  public List<ResourceItem> list(@RequestParam(required=false) String category,
                                 @RequestParam(required=false) String q){
    if(category!=null) return svc.byCategory(category);
    if(q!=null) return svc.listAll().stream().filter(r ->
      r.getTitle()!=null && r.getTitle().toLowerCase().contains(q.toLowerCase())
    ).toList();
    return svc.listAll();
  }

  @PostMapping public ResourceItem create(@RequestBody ResourceItem r){ return svc.create(r); }
  @PutMapping("/{id}") public ResourceItem update(@PathVariable Long id, @RequestBody ResourceItem r){ return svc.update(id,r); }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ svc.delete(id); }
}
