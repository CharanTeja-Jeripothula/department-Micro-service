package com.charanjeri.departments.service.impl;

import com.charanjeri.departments.dto.DepartmentDto;
import com.charanjeri.departments.entity.Department;
import com.charanjeri.departments.repository.DepartmentRepository;
import com.charanjeri.departments.service.DepartmentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final ModelMapper mapper;

    private final DepartmentRepository departmentRepository;

    @Override
    public List<DepartmentDto> getAllDepartments() {
        List<Department> departments = departmentRepository.findAll();
        return departments
                .stream()
                .map(department -> mapper.map(department, DepartmentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentDto createDepartment(DepartmentDto dept) {
        Department department = mapper.map(dept,Department.class);
        return mapper.map(departmentRepository.save(department),DepartmentDto.class);
    }

    @Override
    @Transactional
    public DepartmentDto updateDepartmentById(DepartmentDto dept, Long id) {
        checkDepartmentExists(id);
        Department department = mapper.map(dept, Department.class);
        department.setId(id);
        return mapper.map(departmentRepository.save(department),DepartmentDto.class);
    }

    @Override
    @Transactional
    public boolean deleteDepartmentById(Long id) {
       checkDepartmentExists(id);
       departmentRepository.deleteById(id);
       return true;
    }


    @Override
    public DepartmentDto getDepartmentById(Long id) {
        checkDepartmentExists(id);
        Department dept = departmentRepository.findById(id).get();
        return mapper.map(dept, DepartmentDto.class);
    }

    private void checkDepartmentExists(Long id){
        boolean exists= departmentRepository.existsById(id);
        if(!exists) throw new NoSuchElementException("Department with id = "+ id +" not found!");
    }
}
