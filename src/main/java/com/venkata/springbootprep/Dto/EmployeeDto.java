package com.venkata.springbootprep.Dto;

import com.venkata.springbootprep.Model.DepartmentModel;

import java.util.List;

public record EmployeeDto(
        Integer id,
        String firstName,
        String LastName,
        List<DepartmentDto> departments
) {
}
