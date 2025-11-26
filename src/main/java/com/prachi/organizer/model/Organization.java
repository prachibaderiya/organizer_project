package com.prachi.organizer.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
@Entity
@Table(name = "organizations", indexes = {
@Index(name = "idx_org_name", columnList = "name"),
@Index(name = "idx_org_email", columnList = "email"),
@Index(name = "idx_org_phone", columnList = "phone")
})
@EntityListeners(AuditingEntityListener.class)
public class Organization {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long id;
@Column(name = "organizer_code", unique = true, length = 20)
      private String organizerCode;
@Column(nullable = false)
      private String name;
@Column(nullable = false, unique = true)
      private String email;
@Column(nullable = false, unique = true)
      private String phone;
      private String businessType;
@Enumerated(EnumType.STRING)
      private Status status = Status.ACTIVE;
      private boolean deleted = false;
@CreatedDate
@Column(nullable = false, updatable = false)
      private Instant createdAt;

@LastModifiedDate
      private Instant updatedAt;
// Getters and setters
      public Long getId() { return id; }
      public void setId(Long id)
      { 
    	  this.id = id;
    	  }
public String getOrganizerCode() { 
	return organizerCode;
	}
public void setOrganizerCode(String organizerCode) {
	this.organizerCode =organizerCode;
	}
public String getName() {
	return name;
	}
public void setName(String name) { 
	this.name = name;
	}
public String getEmail() {
	return email; 
	}
public void setEmail(String email) { 
	this.email = email;
	}
public String getPhone() { 
	return phone; 
	}
public void setPhone(String phone) {
	this.phone = phone; 
	}
public String getBusinessType() {
	return businessType; }
public void setBusinessType(String businessType) {
	this.businessType =
businessType; }
public Status getStatus() {
	return status; }
public void setStatus(Status status) { this.status = status; }
public boolean isDeleted() {
	return deleted; }
public void setDeleted(boolean deleted) {
	this.deleted = deleted; }
public Instant getCreatedAt() {
	return createdAt; }
public void setCreatedAt(Instant createdAt) {
	this.createdAt = createdAt; }
public Instant getUpdatedAt() { 
	return updatedAt;
	}
public void setUpdatedAt(Instant updatedAt)
{
	this.updatedAt = updatedAt;
	}
}

