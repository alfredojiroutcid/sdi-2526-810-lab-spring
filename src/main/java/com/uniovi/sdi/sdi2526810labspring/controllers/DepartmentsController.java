package com.uniovi.sdi.sdi2526810labspring.controllers;

import com.uniovi.sdi.sdi2526810labspring.entities.Department;
import com.uniovi.sdi.sdi2526810labspring.services.DepartmentsService;
import com.uniovi.sdi.sdi2526810labspring.validators.DepartmentValidator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/departments")
public class DepartmentsController {
    private final DepartmentsService departmentsService;
    private final DepartmentValidator departmentValidator;

    public DepartmentsController(DepartmentsService departmentsService,
                                 DepartmentValidator departmentValidator) {
        this.departmentsService = departmentsService;
        this.departmentValidator = departmentValidator;
    }

    @GetMapping()
    public String getDepartments(Model departmentModel) {
        departmentModel.addAttribute("departmentsList", departmentsService.getDepartments());
        return "/department/list";
    }

    @GetMapping("/details")
    public String getDepartmentDetail(@RequestParam Long id, Model departmentModel) {
        departmentModel.addAttribute("department", departmentsService.getDepartment(id));
        return "/department/details";
    }

    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        departmentsService.deleteDepartment(id);
        return "redirect:/departments";
    }

    @GetMapping("/add")
    public String getDepartment(Model model) {
        model.addAttribute("department", new Department());
        return "department/add";
    }

    @PostMapping("/add")
    public String setDepartment(@ModelAttribute("department") Department department,
                                BindingResult result) {
        departmentValidator.validate(department, result);

        if (result.hasErrors()) {
            return "department/add";
        }

        departmentsService.addDepartment(department);
        return "redirect:/departments";
    }

    @GetMapping("/edit/{id}")
    public String getEdit(@PathVariable Long id, Model modelDepartment) {
        modelDepartment.addAttribute("department", departmentsService.getDepartment(id));
        return "department/edit";
    }

    @PostMapping("/edit")
    public String setEdit(@ModelAttribute("department") Department department,
                          BindingResult result) {
        departmentValidator.validate(department, result);

        if (result.hasErrors()) {
            return "department/edit";
        }

        departmentsService.editDepartment(department);
        return "redirect:/departments/details?id=" + department.getId();
    }
}