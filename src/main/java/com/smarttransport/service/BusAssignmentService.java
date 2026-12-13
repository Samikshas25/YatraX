package com.smarttransport.service;

import com.smarttransport.model.BusAssignment;
import com.smarttransport.repository.BusAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusAssignmentService {

    @Autowired
    private BusAssignmentRepository repository;

    public BusAssignment save(BusAssignment assignment) {
        return repository.save(assignment);
    }

    public List<BusAssignment> getAll() {
        return repository.findAll();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}