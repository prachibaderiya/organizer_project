package com.prachi.organizer.dto;

public class OrganizerListDto {
private Long id;
private String organizerCode;
private String name;
private String email;
private String phone;
public OrganizerListDto(Long id, String organizerCode, String name, String
email, String phone) {
this.id = id; this.organizerCode = organizerCode; this.name = name;
this.email = email; this.phone = phone;
}
// getters
public Long getId() { return id; }
public String getOrganizerCode() { return organizerCode; }
public String getName() { return name; }
public String getEmail() { return email; }
public String getPhone() { return phone; }
}
