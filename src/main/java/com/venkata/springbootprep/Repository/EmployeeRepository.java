package com.venkata.springbootprep.Repository;

import com.venkata.springbootprep.Model.EmployeeModel;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<EmployeeModel, Integer>, JpaSpecificationExecutor<EmployeeModel>
{


    @EntityGraph(value = "Employee.withDepartment", type = EntityGraph.EntityGraphType.LOAD)
    List<EmployeeModel> findAll(Specification<EmployeeModel> spec);
    @EntityGraph(value = "Employee.withDepartment", type = EntityGraph.EntityGraphType.LOAD)
    List<EmployeeModel> findAll();
}
