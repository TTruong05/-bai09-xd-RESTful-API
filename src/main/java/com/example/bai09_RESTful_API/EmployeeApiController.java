package com.example.bai09_RESTful_API;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeApiController {
    private static final List<Employee> employees = new ArrayList<>();

    static {
        employees.add(new Employee(1, "Nguyen Van A", "Developer"));
        employees.add(new Employee(2, "Tran Thi B", "Tester"));
        employees.add(new Employee(3, "Le Van C", "Manager"));
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        return employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

class Employee {
    private int id;
    private String name;
    private String position;

    public Employee(int id, String name, String position) {
        this.id = id;
        this.name = name;
        this.position = position;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPosition() { return position; }
}
