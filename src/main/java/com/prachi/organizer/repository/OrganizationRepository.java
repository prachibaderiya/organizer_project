package com.prachi.organizer.repository;

import com.prachi.organizer.model.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;
public interface OrganizationRepository extends JpaRepository<Organization,
Long> {
boolean existsByEmailAndDeletedFalse(String email);
boolean existsByPhoneAndDeletedFalse(String phone);

@Query("""
SELECT o FROM Organization o 
WHERE o.deleted = false 
  AND (
       LOWER(o.name) LIKE LOWER(CONCAT('%', :q, '%')) 
       OR LOWER(o.email) LIKE LOWER(CONCAT('%', :q, '%')) 
       OR o.phone LIKE CONCAT('%', :q, '%')
      )
""")

       Page<Organization> search(@Param("q") String q, Pageable pageable);
       Optional<Organization> findByIdAndDeletedFalse(Long id);
}