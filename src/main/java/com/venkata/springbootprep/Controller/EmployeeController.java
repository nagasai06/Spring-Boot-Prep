package com.venkata.springbootprep.Controller;

import com.venkata.springbootprep.Dto.EmployeeDto;
import com.venkata.springbootprep.Service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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

    @PostMapping("/search")
    @Operation(summary = "Dynamic search",description = "Implemented using specifications, firstName and lastName should be in format Like, department value should be exact")
    public ResponseEntity<List<EmployeeDto>> searchEmployees(@RequestBody Map<String,String> search){
        return ResponseEntity.ok(employeeService.searchEmployees(search));
    }
}
