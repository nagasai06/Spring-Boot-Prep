package com.venkata.springbootprep.Service;

import com.venkata.springbootprep.Dto.EmployeeDto;
import com.venkata.springbootprep.Model.EmployeeModel;
import com.venkata.springbootprep.Repository.EmployeeRepository;
import com.venkata.springbootprep.Specifications.EmployeeSpecs;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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

    /*
    For below specifications have been used to search dynamically
    the search criteria is stored in a Map ex: firstName = john initially the specificatino is set to null the Specification.where(null) has been depricated so Specification.unrestricted() is used
    the predicates are defined in EmployeeSpecs class.
    The repository method findAll is called with the Spec also the employee repository extends JpaSpecificationExecutor<EmployeeModel> on top of JpaRepository

     */
    public List<EmployeeDto> searchEmployees(Map<String,String> search) {
        Specification<EmployeeModel> specification = Specification.unrestricted();

        if(StringUtils.hasLength(search.get("firstName"))){
            specification = specification.and(EmployeeSpecs.hasFirstNameLike(search.get("firstName")));
        }
        if(StringUtils.hasLength(search.get("lastName"))){
            specification=specification.and(EmployeeSpecs.hasLastNameLike(search.get("lastName")));
        }
        if(StringUtils.hasLength(search.get("department"))){
            specification=specification.and(EmployeeSpecs.hasDepartment(search.get("department")));
        }
        var employee = employeeRepository.findAll(specification);
        return employee.stream().map(employeeMapper::fromMapper).toList();
    }

}
