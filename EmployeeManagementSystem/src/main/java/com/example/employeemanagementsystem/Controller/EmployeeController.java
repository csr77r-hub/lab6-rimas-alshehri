package com.example.employeemanagementsystem.Controller;

import com.example.employeemanagementsystem.Api.ApiResponse;
import com.example.employeemanagementsystem.Model.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
    ArrayList<Employee> employees = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEmployees() {
        return ResponseEntity.status(200).body(employees);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody @Valid Employee employee, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        employee.setOnLeave(false);
        employees.add(employee);
        return ResponseEntity.status(200).body(new ApiResponse("Employee added successfully."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable String id, @RequestBody @Valid Employee employee, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (int id1 = 0; id1 < employees.size(); id1++) {
            if (employees.get(id1).getId().equals(id)) {
                employees.set(id1, employee);
                return ResponseEntity.status(200).body(new ApiResponse("Employee update successfully."));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id) {
        for (int e = 0; e < employees.size(); e++) {
            if (employees.get(e).getId().equals(id)) {
                employees.remove(e);
                return ResponseEntity.status(200).body(new ApiResponse("Employee delete successfully."));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

    @GetMapping("/search/{position}")
    public ResponseEntity<?> searchEmployee(@PathVariable String position) {
        ArrayList<Employee> employees1 = new ArrayList<>();

        if (position.equals("supervisor") || position.equals("coordinator")) {
            for (int s = 0; s < employees.size(); s++) {
                if (employees.get(s).getPosition().equals(position)) {
                    employees1.add(employees.get(s));
                }
            }
            return ResponseEntity.status(200).body(employees1);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Position must be supervisor or coordinator."));
    }


    @GetMapping("/age/{minAge}/{maxAge}")
    public ResponseEntity<?> getEmployeeAge(@PathVariable int minAge, @PathVariable int maxAge) {
        ArrayList<Employee> employees2 = new ArrayList<>();
        if (minAge > maxAge) {
            return ResponseEntity.status(400).body(new ApiResponse("Invalid"));
        }
        for (Employee e : employees) {
            if (e.getAge() >= minAge && e.getAge() <= maxAge) {
                employees2.add(e);
            }
        }
        return ResponseEntity.status(200).body(employees2);
    }


    @PutMapping("/apply/{id}")
    public ResponseEntity<?> applyAnnualLeave(@PathVariable String id) {
        for (int a = 0; a < employees.size(); a++) {
            if (employees.get(a).getId().equals(id)) {
                if (employees.get(a).isOnLeave()) {
                    return ResponseEntity.status(400).body(new ApiResponse("already on Leave."));
                }
                if (employees.get(a).getAnnualLeave() < 1) {
                    return ResponseEntity.status(400).body(new ApiResponse("has no annual leave."));
                }
                employees.get(a).setOnLeave(true);
                employees.get(a).setAnnualLeave(employees.get(a).getAnnualLeave() - 1);
                return ResponseEntity.status(200).body(new ApiResponse("annual leave applied successfully."));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

    @GetMapping("/getNo")
    public ResponseEntity<?> getEmployeeNoAnnualLeave() {
        ArrayList<Employee> employees3 = new ArrayList<>();

        for (int n = 0; n < employees.size(); n++) {
            if (employees.get(n).getAnnualLeave() == 0) {
                employees3.add(employees.get(n));
            }
        }
        return ResponseEntity.status(200).body(employees3);
    }

    @PutMapping("/promote/{id}/{requester}")
    public ResponseEntity<?> promoteEmployee(@PathVariable String id, @PathVariable String requester) {
        Employee requester1 = null;
        Employee employee = null;

        for (int r = 0; r < employees.size(); r++) {
            if (employees.get(r).getId().equals(id)) {
                employee = employees.get(r);
            }
            if (employees.get(r).getId().equals(requester)) {
                requester1 = employees.get(r);
            }
        }
        if (employee == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Employee not found."));
        }
        if (requester1 == null) {
            return ResponseEntity.status(400).body(new ApiResponse("requester not found"));
        }
        if (!requester1.getPosition().equals("supervisor")) {
            return ResponseEntity.status(400).body(new ApiResponse("Not supervisor."));
        }
        if (employee.getAge() >= 30) {
            return ResponseEntity.status(400).body(new ApiResponse("Age should be at least 30 years."));
        }
        if (employee.isOnLeave()) {
            return ResponseEntity.status(400).body(new ApiResponse("Employee currently on leave."));
        }
        employee.setPosition("supervisor");
        return ResponseEntity.status(200).body(new ApiResponse("Employee promoted successfully."));
    }
}