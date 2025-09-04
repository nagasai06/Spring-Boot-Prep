package com.venkata.springbootprep.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "employee")
@NamedEntityGraph(
        name = "Employee.withDepartment",
        attributeNodes = @NamedAttributeNode("departments")
)
//If there is a named entity graph on employeeModel entity here then the repository method should call
//the entity graph with name on desired method that we want to fetch eager for attribute nodes(department)
//@EntityGraph(value = "Employee.withDepartment", type = EntityGraph.EntityGraphType.LOAD)
//List<EmployeeModel> findAll();
public class EmployeeModel {
    @Id
    @GeneratedValue
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    @ManyToMany
    @JoinTable(
            name = "employee_department",
            joinColumns = @JoinColumn(name="employee_id"),
            inverseJoinColumns = @JoinColumn(name="department_id")
    )
    private Set<DepartmentModel> departments = new HashSet<>();
}
/*
if we want to have in line entity graph then no need to define anything on this employeeModel
no need to have @NamedEntityGraph annotation on this entity just have the below in repository
@EntityGraph(attributePaths={"departments"}, type = EntityGraph.EntityGraphType.Load) Load is the default type if none is specified
List<EmployeeModel> findAll();
 */

/*
Join fetch
for Join fetch as well there is no need to have anything on Entity just modify the DAO (Repository)
@Query("SELECT DISTINCT e FROM EmployeeModel e JOIN FETCH e.departments")
List<EmployeeModel> findAllWithDepartments();
if we have one more column other than department say manager
@Query("SELECT DISTINCT e FROM EmployeeModel e JOIN FETCH e.departments JOIN FETCH e.manager")
List<EmployeeModel> findAllWithDepartmentsAndManager();
 */