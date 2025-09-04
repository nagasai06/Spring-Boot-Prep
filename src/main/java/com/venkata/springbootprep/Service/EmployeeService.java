package com.venkata.springbootprep.Service;

import com.venkata.springbootprep.Dto.EmployeeDto;
import com.venkata.springbootprep.Model.EmployeeModel;
import com.venkata.springbootprep.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    //In below N+1 is not accesses as employee is accessed by id total SQL queries would be 1+1
    //1 for employee and the other 1 for departments
    public EmployeeDto employeeById(Integer userId){
        var employee = employeeRepository.findById(userId).orElseThrow(()->new RuntimeException(
                String.format("Employee not found by id")
        ));
        return employeeMapper.fromMapper(employee);
    }

    //Now the below triggers N+1 because for each employee in List of employees
    //query to fetch department is executed
    //i.e 1 query to get all employees and N queries to get departments for all N employees each.
    //Can be solved using fetch Join, Named Entity Graph and in-line entity graph
    //see Model.EmployeeModel for all the ways to solve it.
    public List<EmployeeDto> allEmployees(){
        var employee = employeeRepository.findAll();
        return employee.stream().map(employeeMapper::fromMapper).toList();

    }
}
