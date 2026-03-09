package com.uniovi.sdi.sdi2526810labspring.services;

import com.uniovi.sdi.sdi2526810labspring.entities.Department;
import com.uniovi.sdi.sdi2526810labspring.repositories.DepartmentsRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentsService {
    private final DepartmentsRepository departmentsRepository;

    public DepartmentsService(DepartmentsRepository departmentsRepository) {
        this.departmentsRepository = departmentsRepository;
    }

    public List<Department> getDepartments() {
        List<Department> departments = new ArrayList<>();
        departmentsRepository.findAll().forEach((departments::add));
        return departments;
    }

    public Department getDepartment(Long id) {
        return departmentsRepository.findById(id).orElse(null);
    }

    public void addDepartment(Department department) {
        departmentsRepository.save(department);
    }

    public void deleteDepartment(Long id) {
        departmentsRepository.deleteById(id);
    }

    public void editDepartment(Department department) {
        if(departmentsRepository.existsById(department.getId())){
            Department departmentToEdit = departmentsRepository.findById(department.getId()).orElse(null);
            if (departmentToEdit != null) {
                departmentToEdit.setCode(department.getCode());
                departmentToEdit.setName(department.getName());
                departmentToEdit.setFaculty(department.getFaculty());
                departmentToEdit.setPhone(department.getPhone());
                departmentToEdit.setProfessors(department.getProfessors());
                departmentsRepository.save(departmentToEdit);
            }
        } 
    }
}