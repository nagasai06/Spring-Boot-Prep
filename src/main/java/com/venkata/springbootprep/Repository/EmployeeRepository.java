package com.venkata.springbootprep.Repository;

import com.venkata.springbootprep.Model.EmployeeModel;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<EmployeeModel, Integer> {


    @EntityGraph(value = "Employee.withDepartment", type = EntityGraph.EntityGraphType.LOAD)
    List<EmployeeModel> findAll();
}
