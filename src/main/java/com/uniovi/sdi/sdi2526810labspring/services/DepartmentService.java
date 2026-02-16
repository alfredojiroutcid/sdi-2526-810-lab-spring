package com.uniovi.sdi.sdi2526810labspring.services;

import com.uniovi.sdi.sdi2526810labspring.entities.Department;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentService {

    private List<Department> departments = new ArrayList<>();

    public DepartmentService() {
        // Datos simulados
        departments.add(new Department("INF", 1L, "Informática", "Ingeniería", 985123456, 40));
        departments.add(new Department("MAT", 2L, "Matemáticas", "Ciencias", 985654321, 25));
        departments.add(new Department("FIS", 3L, "Física", "Ciencias", 985111222, 30));
    }

    public List<Department> findAll() {
        return departments;
    }

    public Department findById(Long id) {
        for (Department d : departments) {
            if (d.getId().equals(id)) {
                return d;
            }
        }
        return null;
    }

    public Department saveDepartment(Department department) {
        return new Department();
    }

    public Department deleteDepartment(Long id) {
        return new Department();
    }

    public Department updateDepartment(Department department) {
        return new Department();
    }
}
