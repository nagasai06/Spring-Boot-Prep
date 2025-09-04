package com.venkata.springbootprep.Service;

import com.venkata.springbootprep.Dto.DepartmentDto;
import com.venkata.springbootprep.Dto.EmployeeDto;
import com.venkata.springbootprep.Model.EmployeeModel;
import org.springframework.stereotype.Service;

@Service
public class EmployeeMapper {
    public EmployeeDto fromMapper(EmployeeModel employeeModel){
        return new EmployeeDto(
                employeeModel.getId(),
                employeeModel.getFirstName(),
                employeeModel.getLastName(),
                employeeModel.getDepartments().stream().map(
                        k->new DepartmentDto(k.getId(),k.getName())
                ).toList()
        );
    }
}
