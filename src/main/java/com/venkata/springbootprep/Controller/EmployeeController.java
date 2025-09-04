package com.venkata.springbootprep.Controller;

import com.venkata.springbootprep.Dto.EmployeeDto;
import com.venkata.springbootprep.Service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    @GetMapping("/{userId}")
    @Operation(summary = "Get employee by ID", description = "Provide an ID to look up specific employee")
    public ResponseEntity<EmployeeDto> searchEmployeeById(@PathVariable("userId") Integer userId){
        return ResponseEntity.ok(employeeService.employeeById(userId));
    }
    @GetMapping
    @Operation(summary = "Get all employees and their respective departments", description = "N+1 problem for departments is resolved by using NamedEntityGraphs")
    public ResponseEntity<List<EmployeeDto>> searchEmployees(){
        return ResponseEntity.ok(employeeService.allEmployees());
    }
}
