package ir.employees.Service;

import ir.employees.Entity.Employee;
import ir.employees.Request.EmployeeRequest;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(long id);

    Employee save(EmployeeRequest employeeRequest);

    Employee update(long id , EmployeeRequest employeerequest);
    Employee convertToEmployee(long id , EmployeeRequest employeeRequest);
    void deleteById(long id);
}
