package com.prachi.organizer.controller;

import com.prachi.organizer.dto.OrganizerDetailDto;
import com.prachi.organizer.dto.OrganizerCreateDto;
import com.prachi.organizer.dto.OrganizerListDto;
import com.prachi.organizer.service.OrganizerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
@RestController
@RequestMapping("/api/organizers") 
public class OrganizerController {
@Autowired
private OrganizerService service;
@PostMapping
public ResponseEntity<OrganizerDetailDto> create(@Valid @RequestBody
OrganizerCreateDto dto) {
OrganizerDetailDto created = service.create(dto);
URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
.buildAndExpand(created.getId()).toUri();
return ResponseEntity.created(location).body(created);
}
@GetMapping("/{id}")
public ResponseEntity<OrganizerDetailDto> getOne(@PathVariable Long id) {
return ResponseEntity.ok(service.getById(id));
}
@GetMapping("/search")
public ResponseEntity<Page<OrganizerListDto>> search(
@RequestParam(name = "q", required = false) String q,
@RequestParam(name = "page", defaultValue = "0") int page,
@RequestParam(name = "size", defaultValue = "10") int size,
@RequestParam(name = "sortBy", defaultValue = "name") String sortBy,
@RequestParam(name = "direction", defaultValue = "asc") String
direction
) {

Page<OrganizerListDto> results = service.search(q, page, size, sortBy,
direction);
return ResponseEntity.ok(results);
}
}