package com.smarttransport.repository;

import com.smarttransport.model.BusAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusAssignmentRepository
        extends JpaRepository<BusAssignment, Long> {
}