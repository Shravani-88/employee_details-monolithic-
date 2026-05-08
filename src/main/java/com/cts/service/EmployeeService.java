package com.cts.service;

import com.cts.dto.EmployeeRequestDTO;
import com.cts.dto.EmployeeResponseDTO;
import com.cts.entity.Employee;
import com.cts.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    // ─── Mapper helpers ───────────────────────────────
    private EmployeeResponseDTO toResponseDTO(Employee e) {
        return new EmployeeResponseDTO(
                e.getId(),
                e.getName(),
                e.getEmail(),
                e.getDepartment()
        );
    }

    private Employee toEntity(EmployeeRequestDTO dto) {
        Employee e = new Employee();
        e.setName(dto.getName());
        e.setEmail(dto.getEmail());
        e.setDepartment(dto.getDepartment());
        return e;
    }

    // ─── CREATE ───────────────────────────────────────
    public EmployeeResponseDTO create(EmployeeRequestDTO dto) {
        Employee saved = repo.save(toEntity(dto));
        return toResponseDTO(saved);
    }

    // ─── READ ALL ─────────────────────────────────────
    public List<EmployeeResponseDTO> getAll() {
        return repo.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    // ─── READ ONE ─────────────────────────────────────
    public EmployeeResponseDTO getById(Long id) {
        Employee e = repo.findById(id).orElseThrow();
        return toResponseDTO(e);
    }

    // ─── UPDATE ───────────────────────────────────────
    public EmployeeResponseDTO update(Long id, EmployeeRequestDTO dto) {
        Employee existing = repo.findById(id).orElseThrow();
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setDepartment(dto.getDepartment());
        return toResponseDTO(repo.save(existing));
    }

    // ─── DELETE ───────────────────────────────────────
    public void delete(Long id) {
        repo.deleteById(id);
    }
}