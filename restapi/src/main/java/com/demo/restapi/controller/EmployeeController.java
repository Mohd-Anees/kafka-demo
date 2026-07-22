package com.demo.restapi.controller;


import com.demo.restapi.entities.Employee;
import com.demo.restapi.serivice.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
  private final  EmployeeService employeeService;
     EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
     }

    @GetMapping
    List<Employee> getEmployee(){
        return employeeService.getEmployee();
    }

    //GET /employees/1
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable long id) {
        Employee employee = employeeService.getEmployee(id);
        return ResponseEntity.ok(employee);
    }

//GET /employees/pagination?page=0&size=5
    @GetMapping("/pagination")
    public ResponseEntity<Page<Employee>> getEmployeesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return ResponseEntity.ok(employeeService.getEmployeesWithPagination(page, size));
    }


    //GET /employees/sort?field=name
    @GetMapping("/sort")
    public ResponseEntity<List<Employee>> getEmployeesSorted(
            @RequestParam String field) {

        return ResponseEntity.ok(employeeService.getEmployeesSorted(field));
    }

//GET /employees/page-sort?page=0&size=5&field=salary
    @GetMapping("/page-sort")
    public ResponseEntity<Page<Employee>> getEmployeesPageSort(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String field) {

        return ResponseEntity.ok(
                employeeService.getEmployeesPageSort(page, size, field)
        );
    }




}
