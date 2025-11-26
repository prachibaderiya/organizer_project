package com.prachi.organizer.service;

import com.prachi.organizer.dto.OrganizerCreateDto;
import com.prachi.organizer.dto.OrganizerDetailDto;
import com.prachi.organizer.dto.OrganizerListDto;
import com.prachi.organizer.exception.ConflictException;
import com.prachi.organizer.exception.ResourceNotFoundException;
import com.prachi.organizer.model.Organization;
import com.prachi.organizer.model.Status;
import com.prachi.organizer.repository.OrganizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.stream.Collectors;
@Service
public class OrganizerService {
@Autowired
private OrganizationRepository repo;

@Transactional
public OrganizerDetailDto create(OrganizerCreateDto req) {
if (repo.existsByEmailAndDeletedFalse(req.getEmail())) {
throw new ConflictException("Email already exists");
}
if (repo.existsByPhoneAndDeletedFalse(req.getPhone())) {
throw new ConflictException("Phone already exists");
}
Organization org = new Organization();
org.setName(req.getName());
org.setEmail(req.getEmail());
org.setPhone(req.getPhone());
org.setBusinessType(req.getBusinessType());
org.setStatus(Status.ACTIVE);
org = repo.saveAndFlush(org); // get id
String code = String.format("ORG%06d", org.getId());
org.setOrganizerCode(code);
org = repo.save(org);
return toDetailDto(org);
}
public OrganizerDetailDto getById(Long id) {
Organization org = repo.findByIdAndDeletedFalse(id).orElseThrow(() ->
new ResourceNotFoundException("Organizer not found"));
return toDetailDto(org);
}
public Page<OrganizerListDto> search(String q, int page, int size, String
sortBy, String direction) {
Sort sort = Sort.by(direction.equalsIgnoreCase("desc") ?
Sort.Direction.DESC : Sort.Direction.ASC, sortBy);
Pageable pageable = PageRequest.of(page, size, sort);
Page<Organization> p = repo.search(q == null ? "" : q, pageable);
return p.map(o -> new OrganizerListDto(o.getId(), o.getOrganizerCode(),
o.getName(), o.getEmail(), o.getPhone()));
}
private OrganizerDetailDto toDetailDto(Organization o) {
return new OrganizerDetailDto(o.getId(), o.getOrganizerCode(),
o.getName(), o.getEmail(), o.getPhone(), o.getBusinessType(), o.getStatus(),
o.getCreatedAt(), o.getUpdatedAt());
}
}