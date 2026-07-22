package com.demo.restapi.serivice;

import com.demo.restapi.entities.Employee;
import com.demo.restapi.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }


    public List<Employee> getEmployee() {
        return employeeRepository.findAll();
    }

    public Employee getEmployee(long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Id not available: " + id));
    }


    public Page<Employee> getEmployeesWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return employeeRepository.findAll(pageable);
    }


    public List<Employee> getEmployeesSorted(String field) {

        return employeeRepository.findAll(Sort.by(field));
    }


    public Page<Employee> getEmployeesPageSort(int page,
                                               int size,
                                               String field) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(field));

        return employeeRepository.findAll(pageable);
    }
}
