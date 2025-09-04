package com.venkata.springbootprep.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity
@Table(name="department")
public class DepartmentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    @ManyToMany(mappedBy = "departments")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<EmployeeModel> employees = new HashSet<>();
}
