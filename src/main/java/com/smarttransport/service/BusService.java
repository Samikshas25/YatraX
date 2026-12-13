
package com.smarttransport.service;

import com.smarttransport.model.Bus;
import com.smarttransport.repository.BusRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusService {

    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    // Add a new bus
    public Bus saveBus(Bus bus) {
        if (bus.getCapacity() <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be greater than zero");
        }

        if (bus.getBusNumber() == null ||
                bus.getBusNumber().isBlank()) {
            throw new IllegalArgumentException(
                    "Bus number is required");
        }

        if (bus.getId() == null) {
            if (busRepository.existsByBusNumber(bus.getBusNumber())) {
                throw new IllegalArgumentException(
                        "Bus number already exists");
            }

            bus.setAvailableSeats(bus.getCapacity());
        }

        return busRepository.save(bus);
    }

    // Get all buses
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    // Get bus by ID
    public Bus getBusById(Long id) {
        return busRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Bus not found"));
    }

    // Update bus details
    public Bus updateBus(Long id, Bus updatedBus) {
        Bus existingBus = getBusById(id);

        if (updatedBus.getCapacity() <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be greater than zero");
        }

        boolean duplicate = busRepository
                .findByBusNumber(updatedBus.getBusNumber())
                .filter(bus -> !bus.getId().equals(id))
                .isPresent();

        if (duplicate) {
            throw new IllegalArgumentException(
                    "Bus number already exists");
        }

        int occupiedSeats = existingBus.getCapacity()
                - existingBus.getAvailableSeats();

        if (updatedBus.getCapacity() < occupiedSeats) {
            throw new IllegalArgumentException(
                    "Capacity cannot be less than occupied seats");
        }

        existingBus.setBusName(updatedBus.getBusName());
        existingBus.setBusNumber(updatedBus.getBusNumber());
        existingBus.setBusType(updatedBus.getBusType());
        existingBus.setCapacity(updatedBus.getCapacity());
        existingBus.setAvailableSeats(
                updatedBus.getCapacity() - occupiedSeats);
        existingBus.setStatus(updatedBus.getStatus());

        return busRepository.save(existingBus);
    }

    // Delete bus
    public void deleteBus(Long id) {
        Bus bus = getBusById(id);
        busRepository.delete(bus);
    }
}