package com.prachi.organizer.dto;
import com.prachi.organizer.model.Status;
import java.time.Instant;
public class OrganizerDetailDto {
private Long id;
private String organizerCode;
private String name;
private String email;
private String phone;
private String businessType;
private Status status;
private Instant createdAt;
private Instant updatedAt;
public OrganizerDetailDto(Long id, String organizerCode, String name,
String email, String phone, String businessType, Status status, Instant

createdAt, Instant updatedAt) {
this.id = id; this.organizerCode = organizerCode; this.name = name;
this.email = email; this.phone = phone; this.businessType = businessType;
this.status = status; this.createdAt = createdAt; this.updatedAt = updatedAt;
}
// getters
public Long getId() { return id; }
public String getOrganizerCode() { return organizerCode; }
public String getName() { return name; }
public String getEmail() { return email; }
public String getPhone() { return phone; }
public String getBusinessType() { return businessType; }
public Status getStatus() { return status; }
public Instant getCreatedAt() { return createdAt; }
public Instant getUpdatedAt() { return updatedAt; }

}
