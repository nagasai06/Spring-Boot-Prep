package com.venkata.springbootprep.Specifications;

import com.venkata.springbootprep.Model.EmployeeModel;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;
/*
to ignore case sensitiveness we convert all data to lowe case the root gets the entity it is like
 the sql analogy (FROM EmployeeTable). root.get("name") fetches the column from table
 CriteriaBuilder provides predicates (conditions)
 cb.equal(path, value)
 cb.like(path, "%something%")
 cb.greaterThan(path, value)
 cb.and(pred1, pred2)
 cb.or(pred1, pred2)
 CriteriaQuery is actual query object
 CriteriaQuery<EmployeeModel> query = cb.createQuery(EmployeeModel.class);
Root<EmployeeModel> root = query.from(EmployeeModel.class);

query.select(root).where(cb.equal(root.get("firstName"), "John"));

 */
public class EmployeeSpecs {

    public static Specification<EmployeeModel> hasFirstNameLike(String givenFirstName) {
        return (Root<EmployeeModel> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(cb.lower(root.get("firstName")),"%"+givenFirstName.toLowerCase()+"%");
    }
    public static Specification<EmployeeModel> hasLastNameLike(String givenLastName) {
        return (Root<EmployeeModel> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(cb.lower(root.get("lastName")),"%"+givenLastName.toLowerCase()+"%");
    }
    public static Specification<EmployeeModel> hasDepartment(String givenDepartment) {
        return (Root<EmployeeModel> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.equal(cb.lower(root.join("departments").get("name")),givenDepartment.toLowerCase());
    }
}
/*
Specification is functional interface as it has only 1 abstract method toPredicate so we use lambda expression in above
@Override
public Predicate toPredicate(Root<EmployeeModel> root, CriteriaQuery<?> query, CriteriaBuilder cb){
    Predicate firstNamePredicate= cb.like(root.get("firstName"),"%"+firstName+"%");
    Predicate deptPredicate = cb.equal(root.join("departments").get("name"),deptName);

    query.distinct=true;
    query.orderBy(cb.asc(root.get("lastName")));

    return cb.and(firstNamePredicate,deptPredicate);

 */