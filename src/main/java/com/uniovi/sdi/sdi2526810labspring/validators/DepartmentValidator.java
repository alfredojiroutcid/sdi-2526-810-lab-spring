package com.uniovi.sdi.sdi2526810labspring.validators;

import com.uniovi.sdi.sdi2526810labspring.entities.Department;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class DepartmentValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Department.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Department department = (Department) target;

        if (department.getCode() == null || department.getCode().isBlank()) {
            errors.rejectValue("code", "Error.empty");
        }
        if (department.getName() == null || department.getName().isBlank()) {
            errors.rejectValue("name", "Error.empty");
        }
        if (department.getFaculty() == null || department.getFaculty().isBlank()) {
            errors.rejectValue("faculty", "Error.empty");
        }

        if (department.getCode() != null && department.getCode().length() < 3) {
            errors.rejectValue("code", "Error.department.code.length");
        }
        if (department.getName() != null && department.getName().length() < 3) {
            errors.rejectValue("name", "Error.department.name.length");
        }
        if (department.getFaculty() != null && department.getFaculty().length() < 5) {
            errors.rejectValue("faculty", "Error.department.faculty.length");
        }

        if (department.getPhone() <= 0) {
            errors.rejectValue("phone", "Error.department.phone");
        }

        if (department.getProfessors() < 0) {
            errors.rejectValue("professors", "Error.department.professors");
        }
    }
}