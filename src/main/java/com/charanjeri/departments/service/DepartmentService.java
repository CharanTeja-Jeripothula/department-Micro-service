package com.charanjeri.departments.service;

import com.charanjeri.departments.dto.DepartmentDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface DepartmentService {
    List<DepartmentDto> getAllDepartments();

    DepartmentDto createDepartment(DepartmentDto dept);

    DepartmentDto updateDepartmentById(DepartmentDto dept, Long id);

    DepartmentDto getDepartmentById(Long id);

    boolean deleteDepartmentById(Long id);
}
