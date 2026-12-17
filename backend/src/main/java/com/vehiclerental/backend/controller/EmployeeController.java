package com.vehiclerental.backend.controller;

import com.vehiclerental.backend.entity.Employee;
import com.vehiclerental.backend.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/employees")
public class EmployeeController {
    private final EmployeeService  employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{id}")
    public Employee findById(@PathVariable Integer id){
        return employeeService.findById(id);
    }

    @PostMapping
    public Employee save(@RequestBody Employee employee){
        return employeeService.save(employee);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        employeeService.delete(id);
    }
}
